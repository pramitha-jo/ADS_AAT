class PerformanceTest {

    public void runTest() {

        int size = 5000;

        int insertArr[] = new int[size];
        int searchArr[] = new int[size];

        for (int i = 0; i < size; i++) {
            insertArr[i] = i + 1;
            searchArr[i] = i + 1;
        }

        TwoThreeTree tree = new TwoThreeTree();
        BatchOperations batch = new BatchOperations(tree);
        ParallelExecutor parallel = new ParallelExecutor(tree);

        // First insert data
        batch.batchInsert(insertArr);

        // Sequential Search Test
        long start1 = System.nanoTime();

        for (int i = 0; i < size; i++) {
            tree.search(searchArr[i]);
        }

        long end1 = System.nanoTime();

        long seqTime = end1 - start1;

        // Parallel Search Test
        long start2 = System.nanoTime();

        parallel.parallelBatchSearch(searchArr);

        long end2 = System.nanoTime();

        long parTime = end2 - start2;

        System.out.println("\n===== SEARCH PERFORMANCE REPORT =====");
        System.out.println("Sequential Search Time : " + seqTime + " ns");
        System.out.println("Parallel Search Time   : " + parTime + " ns");

        double speedup = (double) seqTime / parTime;

        System.out.println("Search Speedup         : " + speedup);
    }
}