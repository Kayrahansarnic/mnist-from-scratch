public interface Dataset {

    int size();

    Matrix getInput(int i);

    Matrix getTarget(int i);
}
