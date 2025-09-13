import java.util.List;

public class BucketSortTask implements Runnable {
    private List<Integer> bucket;
    private int[] output;
    private int startPos;
    private int id;

    public BucketSortTask(List<Integer> bucket, int[] output, int startPos, int id) {
        this.bucket = bucket;
        this.output = output;
        this.startPos = startPos;
        this.id = id;
    }

    @Override
    public void run() {
        System.out.println("Hilo " + id + " ordenando bucket con " + bucket.size() + " elementos");
        int[] sub = new int[bucket.size()];
        for (int i = 0; i < bucket.size(); i++) sub[i] = bucket.get(i);

        ShellSort.sort(sub);

        System.arraycopy(sub, 0, output, startPos, sub.length);
        System.out.println("Hilo " + id + " terminó bucket.");
    }
}
