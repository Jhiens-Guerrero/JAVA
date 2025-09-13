public class ShellSortTask implements Runnable {
    private int[] arr;
    private int start, end;
    private int id;

    public ShellSortTask(int[] arr, int start, int end, int id) {
        this.arr = arr;
        this.start = start;
        this.end = end;
        this.id = id;
    }

    @Override
    public void run() {
        System.out.println("🔹 Hilo " + id + " ordenando rango [" + start + ", " + end + ")");
        int[] sub = new int[end - start];
        System.arraycopy(arr, start, sub, 0, sub.length);

        ShellSort.sort(sub);

        System.arraycopy(sub, 0, arr, start, sub.length);
        System.out.println("✅ Hilo " + id + " terminó.");
    }
}