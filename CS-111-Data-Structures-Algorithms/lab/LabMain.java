import java.util.Random;

/** Lab 4: runs the checks and the sorted-versus-shuffled height experiment (Lecture 11, slide 18). */
public class LabMain {
    static int checks = 0, failed = 0;

    static void check(String what, Object expected, Object actual) {
        checks++;
        boolean ok = expected.equals(actual);
        if (!ok) failed++;
        System.out.println((ok ? "PASS " : "FAIL ") + what + (ok ? "" : "  expected " + expected + " got " + actual));
    }

    public static void main(String[] args) {
        // Binary tree checks (Lecture 10 outputs)
        BinaryTree bt = BinaryTree.sample();
        check("height(root)", 2, BinaryTree.height(bt.root));
        check("size(root)", 7, BinaryTree.size(bt.root));
        java.util.List<Integer> o = new java.util.ArrayList<>();
        BinaryTree.preorder(bt.root, o);   check("preorder",  "[50, 25, 12, 37, 75, 62, 84]", o.toString()); o.clear();
        BinaryTree.inorder(bt.root, o);    check("inorder",   "[12, 25, 37, 50, 62, 75, 84]", o.toString()); o.clear();
        BinaryTree.postorder(bt.root, o);  check("postorder", "[12, 37, 25, 62, 84, 75, 50]", o.toString()); o.clear();
        BinaryTree.levelOrder(bt.root, o); check("level",     "[50, 25, 75, 12, 37, 62, 84]", o.toString());

        // BST checks (Lecture 11 outputs)
        BinarySearchTree t = new BinarySearchTree();
        for (int k : new int[]{50, 30, 70, 20, 40, 60, 80, 45}) t.insert(k);
        check("BST inorder",  "20 30 40 45 50 60 70 80", t.inorder());
        check("BST preorder", "50 30 20 40 45 70 60 80", t.preorder());
        check("contains 60", true,  t.contains(60));
        check("contains 55", false, t.contains(55));
        t.delete(50);
        check("delete 50 -> root 60", 60, t.root.key);
        check("inorder still sorted", "20 30 40 45 60 70 80", t.inorder());

        // Why height matters
        System.out.println("\n== Height experiment: 15 keys ==");
        BinarySearchTree sorted = new BinarySearchTree();
        for (int i = 1; i <= 15; i++) sorted.insert(i);
        BinarySearchTree balanced = new BinarySearchTree();
        for (int k : new int[]{8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15}) balanced.insert(k);
        BinarySearchTree shuffled = new BinarySearchTree();
        java.util.List<Integer> keys = new java.util.ArrayList<>();
        for (int i = 1; i <= 15; i++) keys.add(i);
        java.util.Collections.shuffle(keys, new Random(42));
        for (int k : keys) shuffled.insert(k);
        System.out.println("sorted insertion   height = " + sorted.height());
        System.out.println("balanced order     height = " + balanced.height());
        System.out.println("shuffled (seed 42) height = " + shuffled.height());
        check("sorted height", 14, sorted.height());
        check("balanced height", 3, balanced.height());

        System.out.println("\n" + (checks - failed) + "/" + checks + " checks passed");
        if (failed > 0) System.exit(1);
    }
}
