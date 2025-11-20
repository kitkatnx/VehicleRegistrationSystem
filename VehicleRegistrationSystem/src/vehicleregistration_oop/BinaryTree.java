package vehicleregistration_oop;

import java.util.ArrayList;

public class BinaryTree {

    class Node {
        String key;
        ArrayList<Vehicle> list = new ArrayList<>();
        Node left, right;

        Node(String key, Vehicle v) {
            this.key = key;
            list.add(v);
        }
    }

    private Node root;

    public void insert(String key, Vehicle v) {
        root = insertRec(root, key, v);
    }

    private Node insertRec(Node r, String key, Vehicle v) {
        if (r == null) return new Node(key, v);

        int cmp = key.compareToIgnoreCase(r.key);

        if (cmp < 0) r.left = insertRec(r.left, key, v);
        else if (cmp > 0) r.right = insertRec(r.right, key, v);
        else r.list.add(v);

        return r;
    }

    public ArrayList<Vehicle> search(String key) {
        return searchRec(root, key);
    }

    private ArrayList<Vehicle> searchRec(Node r, String key) {
        if (r == null) return new ArrayList<>();

        int cmp = key.compareToIgnoreCase(r.key);

        if (cmp < 0) return searchRec(r.left, key);
        if (cmp > 0) return searchRec(r.right, key);
        return r.list;
    }
}
