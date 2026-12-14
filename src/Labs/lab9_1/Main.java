package Labs.lab9_1;

import java.io.*;
import java.util.*;

public class Main {

    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    static class BST {
        Node root;

        void insert(int x) {
            if (root == null) {
                root = new Node(x);
                return;
            }
            Node cur = root;
            while (true) {
                if (x == cur.key) {
                    return;
                }
                if (x < cur.key) {
                    if (cur.left == null) {
                        cur.left = new Node(x);
                        return;
                    }
                    cur = cur.left;
                } else {
                    if (cur.right == null) {
                        cur.right = new Node(x);
                        return;
                    }
                    cur = cur.right;
                }
            }
        }

        boolean has(int x) {
            Node cur = root;
            while (cur != null) {
                if (x == cur.key) {
                    return true;
                }
                cur = (x < cur.key) ? cur.left : cur.right;
            }
            return false;
        }

        void delete(int x) {
            root = deleteRec(root, x);
        }

        private Node deleteRec(Node node, int x) {
            if (node == null) {
                return null;
            }
            if (x < node.key) {
                node.left = deleteRec(node.left, x);
            } else if (x > node.key) {
                node.right = deleteRec(node.right, x);
            } else {
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                Node succ = node.right;
                while (succ.left != null) {
                    succ = succ.left;
                }
                node.key = succ.key;
                node.right = deleteRec(node.right, succ.key);
            }
            return node;
        }

        Integer next(int x) {
            Integer best = null;
            Node cur = root;
            while (cur != null) {
                if (cur.key > x) {
                    best = cur.key;
                    cur = cur.left;
                } else {
                    cur = cur.right;
                }
            }
            return best;
        }

        Integer prev(int x) {
            Integer best = null;
            Node cur = root;
            while (cur != null) {
                if (cur.key < x) {
                    best = cur.key;
                    cur = cur.right;
                } else {
                    cur = cur.left;
                }
            }
            return best;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        BST bst = new BST();

        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+");
            int x = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
            switch (parts[0]) {
                case "insert": bst.insert(x); break;
                case "delete": bst.delete(x); break;
                case "has":    out.append(bst.has(x) ? "t" : "f").append('\n'); break;
                case "next":   out.append(bst.next(x)).append('\n'); break;
                case "prev":   out.append(bst.prev(x)).append('\n'); break;
            }
        }
        System.out.print(out);
    }
}

