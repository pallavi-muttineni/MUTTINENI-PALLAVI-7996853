public class Exercise40 {

    public static void main(String[] args) throws InterruptedException {

        int count = 100000;

        long start = System.currentTimeMillis();

        Thread[] threads = new Thread[count];

        for (int i = 0; i < count; i++) {
            int id = i;

            threads[i] = Thread.startVirtualThread(() -> {
                System.out.println("Virtual Thread: " + id);
            });
        }

        for (Thread t : threads) {
            t.join();
        }

        long end = System.currentTimeMillis();

        System.out.println("Total virtual threads: " + count);
        System.out.println("Time taken: " + (end - start) + " ms");
    }
}