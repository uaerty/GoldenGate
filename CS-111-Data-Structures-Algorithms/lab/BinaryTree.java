import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** Lab 1: creating a binary tree and walking it (Lecture 10). */
public class BinaryTree {
    Node root;

    /** Builds the tree of Lecture 10, slide 6, by hand with linked nodes. */
    static BinaryTree sample() {
        BinaryTree t = new BinaryTree();
        t.root = new Node(50);
        t.root.left = new Node(25);
        t.root.right = new Node(75);
        t.root.left.left = new Node(12);
        t.root.left.right = new Node(37);
        t.root.right.left = new Node(62);
        t.root.right.right = new Node(84);
        return t;
    }

    // ---- Task A: tree properties ----
    static int height(Node n) {            // edges down to the deepest leaf
        if (n == null) return -1;          // empty tree
        return 1 + Math.max(height(n.left), height(n.right));
    }

    static int size(Node n) {              // number of nodes in a subtree
        if (n == null) return 0;
        return 1 + size(n.left) + size(n.right);
    }

    static int countLeaves(Node n) {
        if (n == null) return 0;
        if (n.left == null && n.right == null) return 1;
        return countLeaves(n.left) + countLeaves(n.right);
    }

    /** Depth = edges from the root down to the node holding key; -1 if absent. */
    static int depth(Node n, int key, int d) {
        if (n == null) return -1;
        if (n.key == key) return d;
        int l = depth(n.left, key, d + 1);
        return (l != -1) ? l : depth(n.right, key, d + 1);
    }

    // ---- Task B: the four traversals ----
    static void preorder(Node n, List<Integer> out) {
        if (n == null) return;
        out.add(n.key);                    // node first
        preorder(n.left, out);
        preorder(n.right, out);
    }

    static void inorder(Node n, List<Integer> out) {
        if (n == null) return;
        inorder(n.left, out);
        out.add(n.key);                    // node between
        inorder(n.right, out);
    }

    static void postorder(Node n, List<Integer> out) {
        if (n == null) return;
        postorder(n.left, out);
        postorder(n.right, out);
        out.add(n.key);                    // node last
    }

    static void levelOrder(Node root, List<Integer> out) {
        if (root == null) return;
        Queue<Node> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node n = q.poll();             // oldest first
            out.add(n.key);
            if (n.left != null)  q.offer(n.left);
            if (n.right != null) q.offer(n.right);
        }
    }

    // ---- Task C: array representation (children at 2i+1 and 2i+2) ----
    static void toArray(Node n, int i, Integer[] a) {
        if (n == null || i >= a.length) return;
        a[i] = n.key;
        toArray(n.left, 2 * i + 1, a);
        toArray(n.right, 2 * i + 2, a);
    }

    static void printAll(String label, Node root, int which) {
        List<Integer> out = new ArrayList<>();
        switch (which) {
            case 0 -> preorder(root, out);
            case 1 -> inorder(root, out);
            case 2 -> postorder(root, out);
            default -> levelOrder(root, out);
        }
        System.out.println(label + out);
    }

    public static void main(String[] args) {
        BinaryTree t = sample();
        System.out.println("== Tree properties ==");
        System.out.println("height(root)   = " + height(t.root));
        System.out.println("height(25)     = " + height(t.root.left));
        System.out.println("height(leaf)   = " + height(t.root.left.left));
        System.out.println("depth(37)      = " + depth(t.root, 37, 0));
        System.out.println("size(root)     = " + size(t.root));
        System.out.println("leaves         = " + countLeaves(t.root));

        System.out.println("== Traversals ==");
        printAll("preorder   : ", t.root, 0);
        printAll("inorder    : ", t.root, 1);
        printAll("postorder  : ", t.root, 2);
        printAll("level order: ", t.root, 3);

        System.out.println("== Array form ==");
        Integer[] a = new Integer[7];
        toArray(t.root, 0, a);
        System.out.println(java.util.Arrays.toString(a));
        System.out.println("children of index 1 are at 3 and 4: " + a[3] + ", " + a[4]);
    }
}
