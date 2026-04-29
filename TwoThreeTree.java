import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

class TwoThreeTree {

    Node root;
    TreeListener listener;

    public void setListener(TreeListener l) {
        this.listener = l;
    }

    private void notifyUI() {
        if (listener != null)
            listener.update(root);
    }

    // ================= INSERT =================
    public void insert(int key) {
        root = insertRec(root, key);
        notifyUI();
    }

    private Node insertRec(Node node, int key) {

        if (node == null) return new Node(key);

        if (node.isLeaf) {

            if (node.numKeys == 1) {
                if (key < node.key1) {
                    node.key2 = node.key1;
                    node.key1 = key;
                } else node.key2 = key;

                node.numKeys = 2;
                return node;
            }

            int[] arr = {node.key1, node.key2, key};
            Arrays.sort(arr);

            Node parent = new Node(arr[1]);
            parent.isLeaf = false;

            parent.left = new Node(arr[0]);
            parent.middle = new Node(arr[2]);

            return parent;
        }

        if (key < node.key1)
            node.left = insertRec(node.left, key);
        else if (node.numKeys == 1 || key < node.key2)
            node.middle = insertRec(node.middle, key);
        else
            node.right = insertRec(node.right, key);

        return node;
    }

    // ================= SEARCH =================
    public boolean search(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(Node node, int key) {

        if (node == null) return false;

        if (node.key1 == key) return true;
        if (node.numKeys == 2 && node.key2 == key) return true;

        if (node.isLeaf) return false;

        if (key < node.key1)
            return searchRec(node.left, key);
        else if (node.numKeys == 1 || key < node.key2)
            return searchRec(node.middle, key);
        else
            return searchRec(node.right, key);
    }

    // ================= DELETE =================
    public String delete(int key) {

        if (!search(key))
            return "❌ " + key + " Not Found";

        List<Integer> list = new ArrayList<>();
        collect(root, list, key);

        root = null;
        for (int v : list)
            root = insertRec(root, v);

        notifyUI();
        return "✔ " + key + " Deleted";
    }

    private void collect(Node node, List<Integer> list, int del) {

        if (node == null) return;

        if (node.isLeaf) {
            if (node.key1 != del) list.add(node.key1);
            if (node.numKeys == 2 && node.key2 != del)
                list.add(node.key2);
            return;
        }

        collect(node.left, list, del);

        if (node.key1 != del) list.add(node.key1);

        collect(node.middle, list, del);

        if (node.numKeys == 2) {
            if (node.key2 != del) list.add(node.key2);
            collect(node.right, list, del);
        }
    }

    // ================= BATCH =================
    public void batchInsert(int[] arr) {
        for (int v : arr) root = insertRec(root, v);
        notifyUI();
    }

    public ArrayList<String> batchSearch(int[] arr) {
        ArrayList<String> res = new ArrayList<>();
        for (int v : arr)
            res.add(v + (search(v) ? " ✔ Found" : " ❌ Not Found"));
        return res;
    }

    public ArrayList<String> batchDelete(int[] arr) {
        ArrayList<String> res = new ArrayList<>();

        for (int v : arr) {
            res.add(delete(v));
        }

        notifyUI();
        return res;
    }

    // ================= PARALLEL =================
    public void parallelInsert(int[] arr) {

        Thread[] t = new Thread[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int v = arr[i];

            t[i] = new Thread(() -> {
                synchronized (this) {
                    root = insertRec(root, v);
                }
            });
            t[i].start();
        }

        joinAll(t);
        notifyUI();
    }

    public ArrayList<String> parallelSearch(int[] arr) {

        ArrayList<String> res = new ArrayList<>();
        AtomicInteger found = new AtomicInteger();

        Thread[] t = new Thread[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int v = arr[i];

            t[i] = new Thread(() -> {
                boolean f = search(v);
                synchronized (res) {
                    res.add(v + (f ? " ✔ Found" : " ❌ Not Found"));
                    if (f) found.incrementAndGet();
                }
            });
            t[i].start();
        }

        joinAll(t);
        res.add("✔ Total Found: " + found.get());
        return res;
    }

    public ArrayList<String> parallelDelete(int[] arr) {

        ArrayList<String> res = new ArrayList<>();
        Thread[] t = new Thread[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int v = arr[i];

            t[i] = new Thread(() -> {
                synchronized (this) {
                    res.add(delete(v));
                }
            });
            t[i].start();
        }

        joinAll(t);
        notifyUI();
        return res;
    }

    private void joinAll(Thread[] t) {
        for (Thread th : t) {
            try { th.join(); } catch (Exception ignored) {}
        }
    }

    // ================= TIME COMPARISON =================
    public String compareInsert(int[] arr) {

        long t1 = System.nanoTime();
        batchInsert(arr);
        long batchTime = System.nanoTime() - t1;

        root = null;

        long t2 = System.nanoTime();
        parallelInsert(arr);
        long parallelTime = System.nanoTime() - t2;

        return "Batch: " + batchTime + " ns\nParallel: " + parallelTime + " ns";
    }
}