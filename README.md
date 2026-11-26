# MNIST from scratch

A neural network that recognises handwritten digits (MNIST), written without
any machine-learning library: first as a NumPy prototype, then in plain Java
with an object-oriented design.

Course project for Object-Oriented Programming, Istanbul Commerce University.

## Results

The Java network (`Main`) reaches **95.71% test accuracy** after one pass over
the 60,000 training images. With a ReLU hidden layer and three passes it
reaches **97.04%**.

| Network | Hidden layer | Learning rate | Epochs | Test accuracy |
|---|---|---|---|---|
| Untrained (random weights) | 128, Sigmoid | – | 0 | 8.89% |
| Softmax regression | none | 0.01 | 3 | 91.02% |
| **784 → 128 → 10 (`Main`)** | **128, Sigmoid** | **0.1** | **1** | **95.71%** |
| 784 → 128 → 10 | 128, Sigmoid | 0.1 | 3 | 96.56% |
| 784 → 128 → 10 | 128, ReLU | 0.01 | 1 | 96.09% |
| 784 → 128 → 10 | 128, ReLU | 0.01 | 3 | **97.04%** |
| 784 → 128 → 10 | 128, ReLU | 0.1 | 1 | 80.26% |

All runs use seed 42 and plain stochastic gradient descent (one image per
update). ReLU needs a smaller learning rate than Sigmoid: at 0.1 many ReLU
units stop activating and accuracy drops to 80%.

The same classes also solve XOR (`XorTest`), the classic problem a network
without a hidden layer cannot learn.

## Running it

Requirements: a JDK (developed with JDK 25; the code uses nothing newer than
Java 8) and the MNIST files in `data/` (download instructions in
[data/README.md](data/README.md)).

From the `java/` folder:

```
cd java
javac -d out src/*.java
java -cp out Main
```

Training takes about a minute and prints:

```
Epoch 1  ortalama loss = 0.2147599611260154
Test doğruluğu: 95,71%
```

In IntelliJ IDEA, open the `java/` folder as a project and run `Main`.

### Live demo

`DigitApp` opens a window where you draw a digit with the mouse. The network
trains for about a minute when the window opens; after that every drawing is
scaled to 28×28 and centred like the MNIST images, and the window shows the
predicted digit, the 28×28 image the network sees and the probability of each
digit.

| Class | Role |
|---|---|
| `DigitCanvas extends JPanel` | Drawing area; turns the drawing into a 784×1 input |
| `PreviewPanel extends JPanel` | Shows the 28×28 input |
| `ProbabilityPanel extends JPanel` | Shows the ten probabilities as bars |
| `DigitApp` | Builds the window and trains the network in the background |

### Other programs in `java/src/`

| Program | What it checks |
|---|---|
| `MatrixTest` | Matrix operations against hand-computed results |
| `ActivationTest` | Sigmoid and ReLU through the same `Activation` reference |
| `DenseLayerTest` | A single layer learns: the loss falls at every step |
| `XorTest` | The whole network solves XOR |
| `MnistDatasetTest` | The MNIST files are read correctly |

## Design

![Class diagram](docs/class-diagram.png)

Every class works on `Matrix`; those arrows are left out of the diagram.

| Class | Responsibility |
|---|---|
| `Matrix` | Holds numbers and does the maths: multiply, add, transpose, element-wise operations |
| `Activation` | Interface for an activation function and its derivative; implemented by `Sigmoid` and `ReLU` |
| `Layer` | Abstract base class of every layer: `forward` and `backward` |
| `DenseLayer` | Fully connected layer: `z = W·x + b`, then the activation |
| `SoftmaxLayer` | Output layer: a `DenseLayer` that turns its outputs into probabilities |
| `Loss` | Interface for an error measure; implemented by `MeanSquaredError` and `CrossEntropy` |
| `Dataset` | Interface for training data; implemented by `XorDataset` and `MnistDataset` |
| `NeuralNetwork` | Keeps the layers in order, trains them and measures accuracy |
| `Main` | Loads MNIST, builds the network, trains and tests it |

### Object-oriented concepts

| Concept | Where |
|---|---|
| Encapsulation | `Matrix` keeps its array private and exposes only methods; a layer's weights `W` and `b` are private; `MnistDataset` stores its images as `private final` and hands them out one at a time |
| Inheritance | `DenseLayer extends Layer`; `SoftmaxLayer extends DenseLayer` and reuses its weights and `W·x + b`, overriding only the two activation steps |
| Polymorphism | `NeuralNetwork` holds a `List<Layer>` and calls `forward`/`backward` without knowing the concrete class; swapping `Sigmoid` for `ReLU`, `MeanSquaredError` for `CrossEntropy`, or `XorDataset` for `MnistDataset` changes one line |
| Abstraction | `Layer` is an abstract class (it holds shared fields); `Activation`, `Loss` and `Dataset` are interfaces (they only define behaviour) |

## How it learns

Training repeats four steps for every image:

1. **Predict (forward):** each layer computes `z = W·x + b` and `a = f(z)`;
   the output of one layer is the input of the next.
2. **Measure the error (loss):** cross-entropy, `−log(probability of the right digit)`.
3. **Find the blame (backward):** going from the last layer to the first, each
   layer computes `dz = grad ⊙ f'(a)`, `dW = dz·xᵀ`, `db = dz`, and passes
   `Wᵀ·dz` back to the previous layer.
4. **Correct (gradient descent):** `W ← W − lr·dW`, `b ← b − lr·db`.

With softmax and cross-entropy together, the gradient at the output is simply
`a − y`, which is why `SoftmaxLayer` passes it through unchanged.

## Structure

```
python/   NumPy prototype (softmax regression notebook)
java/     the Java project (source in java/src)
data/     MNIST files (not committed, see data/README.md)
docs/     UML class diagram
```
