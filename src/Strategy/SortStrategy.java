package Strategy;

import Algorithm.ISortAlgorithm;

public class SortStrategy implements ISortStrategy {
    private ISortAlgorithm algorithm;

    public SortStrategy(ISortAlgorithm algorithm) {
        this.algorithm = algorithm;
    }

    public ISortAlgorithm getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(ISortAlgorithm algorithm) {
        this.algorithm = algorithm;
    }

    @Override
    public void sort(int[] array) {
        algorithm.sort(array);
    }
}
