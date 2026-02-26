import java.util.LinkedList;
import java.util.Queue;

class Tree {

    static void levelOrder(Node root) {
        if (root == null) return;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node curr = q.poll();
            System.out.print(curr.data + " ");

            if (curr.left != null)
                q.add(curr.left);

            if (curr.right != null)
                q.add(curr.right);
        }
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(25);
        root.left.right = new Node(35);
        root.left.right.left = new Node(55);
        root.left.right.right = new Node(60);
        root.right.left = new Node(45);
        root.right.left.right = new Node(50);
        root.right.right = new Node(50);
        root.right.right.left = new Node(80);

        levelOrder(root);
    }
}
