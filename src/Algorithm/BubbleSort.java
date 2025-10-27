package Algorithm;

public class BubbleSort implements ISortAlgorithm {
    @Override
    public void sort(int[] array) {
        System.out.println("Sorting array using Bubble Sort...");
        boolean swapped;
        for (int i = 0; i < array.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        System.out.println("Result: " + java.util.Arrays.toString(array) + "\n");
    }
}
