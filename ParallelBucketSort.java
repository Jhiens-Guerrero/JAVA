import java.util.*;

public class ParallelBucketSort {
    public static void sort(int[] arr, int h) throws InterruptedException {
        int n = arr.length;
        if (n == 0) return;

        int min = Arrays.stream(arr).min().getAsInt();
        int max = Arrays.stream(arr).max().getAsInt();
        int range = max - min + 1;

        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < h; i++) buckets.add(new ArrayList<>());

        for (int v : arr) {
            int idx = (int) (((long)(v - min) * h) / range);
            if (idx >= h) idx = h - 1;
            buckets.get(idx).add(v);
        }

        Thread[] threads = new Thread[h];
        int pos = 0;
        for (int i = 0; i < h; i++) {
            List<Integer> bucket = buckets.get(i);
            threads[i] = new Thread(new BucketSortTask(bucket, arr, pos, i));
            threads[i].start();
            pos += bucket.size();
        }

        for (Thread t : threads) {
            if (t != null) t.join();
        }
    }
}
