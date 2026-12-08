/** Lab 3: an expression tree (Lecture 10, slide 18). Operators are internal nodes, numbers are leaves. */
public class ExpressionTree {
    static class ENode {
        String val;
        ENode left, right;
        ENode(String val) { this.val = val; }
        ENode(String val, ENode l, ENode r) { this.val = val; left = l; right = r; }
    }

    static boolean isOp(String s) { return "+-*/".contains(s) && s.length() == 1; }

    /** Postorder evaluation: operands first, then the operator. */
    static int eval(ENode n) {
        if (!isOp(n.val)) return Integer.parseInt(n.val);
        int a = eval(n.left), b = eval(n.right);
        return switch (n.val) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            default  -> a / b;
        };
    }

    static String infix(ENode n) {         // inorder
        if (!isOp(n.val)) return n.val;
        return "(" + infix(n.left) + " " + n.val + " " + infix(n.right) + ")";
    }

    static String prefix(ENode n) {        // preorder
        if (!isOp(n.val)) return n.val;
        return n.val + " " + prefix(n.left) + " " + prefix(n.right);
    }

    static String postfix(ENode n) {       // postorder
        if (!isOp(n.val)) return n.val;
        return postfix(n.left) + " " + postfix(n.right) + " " + n.val;
    }

    /** Build a tree from a postfix string with a stack: "3 4 + 5 *". */
    static ENode fromPostfix(String s) {
        java.util.ArrayDeque<ENode> st = new java.util.ArrayDeque<>();
        for (String tok : s.trim().split("\\s+")) {
            if (isOp(tok)) { ENode r = st.pop(), l = st.pop(); st.push(new ENode(tok, l, r)); }
            else st.push(new ENode(tok));
        }
        return st.pop();
    }

    public static void main(String[] args) {
        ENode t = new ENode("*", new ENode("+", new ENode("3"), new ENode("4")), new ENode("5"));
        System.out.println("infix   : " + infix(t));
        System.out.println("prefix  : " + prefix(t));
        System.out.println("postfix : " + postfix(t));
        System.out.println("value   : " + eval(t));

        ENode u = fromPostfix("2 3 4 * + 5 -");
        System.out.println("\nfromPostfix(\"2 3 4 * + 5 -\") -> " + infix(u) + " = " + eval(u));
    }
}
