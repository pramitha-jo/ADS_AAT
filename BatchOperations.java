class BatchOperations {

    TwoThreeTree tree;

    public BatchOperations(TwoThreeTree tree) {
        this.tree = tree;
    }

    public void batchInsert(int[] arr) {

        System.out.println("Performing Batch Insert...");

        for (int i = 0; i < arr.length; i++) {
            tree.insert(arr[i]);
        }

        System.out.println("Batch Insert Completed.");
    }

    public void batchSearch(int[] arr) {

        System.out.println("Batch Search Results:");

        for (int i = 0; i < arr.length; i++) {
            if (tree.search(arr[i]))
                System.out.println(arr[i] + " Found");
            else
                System.out.println(arr[i] + " Not Found");
        }
    }
}