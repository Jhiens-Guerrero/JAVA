public class ParallelShellSort {
    public static void sort(int[] arr, int h) throws InterruptedException {
        int n = arr.length;
        int chunk = (n + h - 1) / h;
        Thread[] threads = new Thread[h];

        for (int i = 0; i < h; i++) {
            int start = i * chunk;
            int end = Math.min(start + chunk, n);
            if (start >= end) break;

            threads[i] = new Thread(new ShellSortTask(arr, start, end, i));
            threads[i].start();
        }

        for (Thread t : threads) {
            if (t != null) t.join();
        }

        ShellSort.sort(arr);
        System.out.println("Arreglo fusionado completamente.");
    }
}
