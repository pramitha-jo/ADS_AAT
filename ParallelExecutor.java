import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class ParallelExecutor {

    TwoThreeTree tree;

    public ParallelExecutor(TwoThreeTree tree) {
        this.tree = tree;
    }

    // Parallel Insert
    public void parallelBatchInsert(int[] arr) {

        ExecutorService service = Executors.newFixedThreadPool(4);

        for (int i = 0; i < arr.length; i++) {

            final int key = arr[i];

            service.submit(() -> {
                synchronized (tree) {
                    tree.insert(key);
                    System.out.println("Inserted: " + key);
                }
            });
        }

        shutdownPool(service);

        System.out.println("Parallel Batch Insert Completed.");
    }

    // Parallel Search
    public void parallelBatchSearch(int[] arr) {

        ExecutorService service = Executors.newFixedThreadPool(4);

        for (int i = 0; i < arr.length; i++) {

            final int key = arr[i];

            service.submit(() -> {

                boolean found = tree.search(key);

                if (found)
                    System.out.println(key + " Found by "
                            + Thread.currentThread().getName());
                else
                    System.out.println(key + " Not Found by "
                            + Thread.currentThread().getName());
            });
        }

        shutdownPool(service);

        System.out.println("Parallel Batch Search Completed.");
    }

    private void shutdownPool(ExecutorService service) {

        service.shutdown();

        try {
            service.awaitTermination(1, TimeUnit.MINUTES);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}