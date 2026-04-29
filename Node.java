class Node {
    int key1, key2;
    int numKeys = 1;

    boolean isLeaf = true;

    Node left, middle, right;

    Node(int key) {
        this.key1 = key;
        this.numKeys = 1;
    }
}