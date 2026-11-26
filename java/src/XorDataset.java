/**
 * XOR problemi: girdiler farklıysa 1, aynıysa 0.
 * Tek katmanlı bir ağın çözemediği, gizli katman gerektiren klasik test.
 */
public class XorDataset implements Dataset {
    private final double[][] inputs = {{0, 0}, {0, 1}, {1, 0}, {1, 1}};
    private final double[] targets = {0, 1, 1, 0};

    @Override
    public int size() {
        return inputs.length;
    }

    @Override
    public Matrix getInput(int i) {
        return new Matrix(new double[][]{{inputs[i][0]}, {inputs[i][1]}});
    }

    @Override
    public Matrix getTarget(int i) {
        return new Matrix(new double[][]{{targets[i]}});
    }
}
