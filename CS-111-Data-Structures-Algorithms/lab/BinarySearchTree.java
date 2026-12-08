/** Lab 2: a binary search tree with insert, find, min, max and delete (Lecture 11). */
public class BinarySearchTree {
    Node root;                              // null = empty tree

    // ---- insert: a new key always becomes a new leaf ----
    void insert(int key) { root = insert(root, key); }

    private static Node insert(Node n, int key) {
        if (n == null) return new Node(key);            // empty spot
        if (key < n.key)      n.left  = insert(n.left, key);
        else if (key > n.key) n.right = insert(n.right, key);
        return n;                                       // equal key: ignore duplicate
    }

    // ---- find: follow one path from the root ----
    boolean contains(int key) { return find(key, false) != null; }

    Node find(int key, boolean trace) {
        Node cur = root;
        while (cur != null && cur.key != key) {
            if (trace) System.out.println("  visit " + cur.key);
            cur = (key < cur.key) ? cur.left : cur.right;
        }
        return cur;                                     // null = not found
    }

    // ---- min / max ----
    static Node minNode(Node n) {
        while (n.left != null) n = n.left;              // smaller keys go left
        return n;
    }

    static Node maxNode(Node n) {
        while (n.right != null) n = n.right;            // larger keys go right
        return n;
    }

    // ---- delete: three cases ----
    void delete(int key) { root = delete(root, key); }

    private static Node delete(Node n, int key) {
        if (n == null) return null;                     // not found
        if (key < n.key)      n.left  = delete(n.left, key);
        else if (key > n.key) n.right = delete(n.right, key);
        else {                                          // found it
            if (n.left == null)  return n.right;        // case 1 and 2: 0 or 1 child
            if (n.right == null) return n.left;
            Node s = minNode(n.right);                  // case 3: successor
            n.key = s.key;                              // copy its key
            n.right = delete(n.right, s.key);           // remove the old successor
        }
        return n;
    }

    // ---- traversals and helpers ----
    String inorder()  { StringBuilder sb = new StringBuilder(); inorder(root, sb);  return sb.toString().trim(); }
    String preorder() { StringBuilder sb = new StringBuilder(); preorder(root, sb); return sb.toString().trim(); }

    private static void inorder(Node n, StringBuilder sb) {
        if (n == null) return;
        inorder(n.left, sb);
        sb.append(n.key).append(' ');
        inorder(n.right, sb);
    }

    private static void preorder(Node n, StringBuilder sb) {
        if (n == null) return;
        sb.append(n.key).append(' ');
        preorder(n.left, sb);
        preorder(n.right, sb);
    }

    int height() { return height(root); }

    private static int height(Node n) {
        return (n == null) ? -1 : 1 + Math.max(height(n.left), height(n.right));
    }

    /** Extension task: floor(k) = the largest key that is at most k, or null. */
    Integer floor(int k) {
        Integer best = null;
        Node cur = root;
        while (cur != null) {
            if (cur.key == k) return k;
            if (cur.key < k) { best = cur.key; cur = cur.right; }
            else cur = cur.left;
        }
        return best;
    }

    /** Draws the tree sideways (root at the left) for quick checks in the console. */
    void print() { print(root, 0); }

    private static void print(Node n, int level) {
        if (n == null) return;
        print(n.right, level + 1);
        System.out.println("    ".repeat(level) + n.key);
        print(n.left, level + 1);
    }

    public static void main(String[] args) {
        BinarySearchTree t = new BinarySearchTree();
        for (int k : new int[]{50, 30, 70, 20, 40, 60, 80}) t.insert(k);
        System.out.println("inorder  : " + t.inorder());
        System.out.println("preorder : " + t.preorder());

        System.out.println("\n== find ==");
        System.out.println("find(60)"); System.out.println("  found? " + (t.find(60, true) != null));
        System.out.println("find(55)"); System.out.println("  found? " + (t.find(55, true) != null));

        System.out.println("\n== insert 45 ==");
        t.insert(45);
        System.out.println("inorder  : " + t.inorder());
        System.out.println("preorder : " + t.preorder());
        System.out.println("min = " + minNode(t.root).key + ", max = " + maxNode(t.root).key);
        t.print();

        System.out.println("\n== delete ==");
        t.delete(20);  System.out.println("delete 20 (leaf)     : " + t.inorder());
        t.delete(40);  System.out.println("delete 40 (one child): " + t.inorder());
        t.delete(50);  System.out.println("delete 50 (two kids) : " + t.inorder()
                + "   root is now " + t.root.key);
        t.print();
        System.out.println("floor(65) = " + t.floor(65) + ", floor(10) = " + t.floor(10));
    }
}
