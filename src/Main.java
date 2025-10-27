import Strategy.*;
import Algorithm.*;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] array = generateRandomArray(8);

        System.out.println("Original array: " + Arrays.toString(array) + "\n");

        SortContext context = new SortContext(new SortStrategy(new BubbleSort()));
        context.performSort(array.clone());

        context.setStrategy(new SortStrategy(new QuickSort()));
        context.performSort(array.clone());

        context.setStrategy(new SortStrategy(new MergeSort()));
        context.performSort(array.clone());
    }

    private static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(100);
        }
        return arr;
    }
}
