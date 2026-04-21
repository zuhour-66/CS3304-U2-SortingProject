import java.util.Arrays;
import java.util.Random;

public class SortBenchmark {

    private static final Random RANDOM = new Random();
    private static final int TRIALS = 20;

    public static void main(String[] args) {
        int[] sizes = {10, 50, 100};

        System.out.println("Average execution times over " + TRIALS + " trials:");
        System.out.println();

        for (int n : sizes) {
            double totalMergeTime = 0;
            double totalQuickTime = 0;

            for (int t = 0; t < TRIALS; t++) {
                int[] data = randomArray(n);

                int[] arrMerge = Arrays.copyOf(data, data.length);
                int[] arrQuick = Arrays.copyOf(data, data.length);

                long start, end;

                start = System.nanoTime();
                MergeSort.mergeSort(arrMerge);
                end = System.nanoTime();
                totalMergeTime += (end - start) / 1_000_000.0;

                start = System.nanoTime();
                QuickSort.quickSort(arrQuick);
                end = System.nanoTime();
                totalQuickTime += (end - start) / 1_000_000.0;
            }

            double avgMergeTime = totalMergeTime / TRIALS;
            double avgQuickTime = totalQuickTime / TRIALS;

            System.out.printf(
                    "n = %d -> Merge Sort: %.4f ms | Quick Sort: %.4f ms%n",
                    n, avgMergeTime, avgQuickTime
            );
        }
    }

    private static int[] randomArray(int n) {
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = RANDOM.nextInt(1000);
        }

        return arr;
    }
}