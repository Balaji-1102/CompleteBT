import java.util.*;

class CompleteBT {
    static class Node {
        int data;
        Node left, right;
        Node(int d) { data = d; }
    }

    Node root;

    void insert(int data) {
        Node n = new Node(data);
        if (root == null) { root = n; return; }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node temp = q.poll();
            if (temp.left == null) { temp.left = n; return; }
            else q.add(temp.left);
            if (temp.right == null) { temp.right = n; return; }
            else q.add(temp.right);
        }
    }

    void preorder(Node r) {
        if (r == null) return;
        System.out.print(r.data + " ");
        preorder(r.left);
        preorder(r.right);
    }

    public static void main(String[] args) {
        CompleteBT t = new CompleteBT();
        int[] a = {1,2,3,4,5,6,7};
        for (int x : a) t.insert(x);
        t.preorder(t.root);
    }
}
