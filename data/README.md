# MNIST data

The data files are not committed. Download the dataset from
https://www.kaggle.com/datasets/hojjatk/mnist-dataset (a copy of the
original MNIST files) and unzip it here. The Kaggle zip puts each file
inside a folder of the same name; keep that layout, the code expects it:

```
data/
  train-images-idx3-ubyte/train-images-idx3-ubyte
  train-labels-idx1-ubyte/train-labels-idx1-ubyte
  t10k-images-idx3-ubyte/t10k-images-idx3-ubyte
  t10k-labels-idx1-ubyte/t10k-labels-idx1-ubyte
```

| File | Size in bytes | Why |
|---|---|---|
| `train-images-idx3-ubyte` | 47,040,016 | 16-byte header + 60,000 × 784 pixels |
| `train-labels-idx1-ubyte` | 60,008 | 8-byte header + 60,000 labels |
| `t10k-images-idx3-ubyte` | 7,840,016 | 16-byte header + 10,000 × 784 pixels |
| `t10k-labels-idx1-ubyte` | 10,008 | 8-byte header + 10,000 labels |

If a size differs, the file is still compressed or damaged.
