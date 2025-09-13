import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int n = 5000000; // n es el tamaño del arreglo
        int h = 8;       // h es el número de hilos

        int[] data1 = new int[n];
        int[] data2 = new int[n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            int val = rand.nextInt(100);
            data1[i] = val;
            data2[i] = val;
        }

        System.out.println("🔹 Arreglo original:");
        for (int val : data1) System.out.print(val + " ");
        System.out.println("\n");

        // Tiempo Shell paralelo
        long t1 = System.currentTimeMillis();
        ParallelShellSort.sort(data1, h);
        long t2 = System.currentTimeMillis();
        long tiempoShell = (t2 - t1);

        // Tiempo Bucket paralelo
        long t3 = System.currentTimeMillis();
        ParallelBucketSort.sort(data2, h);
        long t4 = System.currentTimeMillis();
        long tiempoBucket = (t4 - t3);

        // Resultados ordenados
        System.out.println("🔹 Resultado Shell:");
        for (int val : data1) System.out.print(val + " ");
        System.out.println("\n");

        System.out.println("🔹 Resultado Bucket:");
        for (int val : data2) System.out.print(val + " ");
        System.out.println("\n");

        // Tiempos al final
        System.out.println("⏱️ Tiempos de ejecución:");
        System.out.println("   - Shell paralelo: " + tiempoShell + " ms");
        System.out.println("   - Bucket paralelo: " + tiempoBucket + " ms");
    }
}

