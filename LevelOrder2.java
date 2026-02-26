import java.util.Queue;
import java.util.LinkedList;
class Node{
    int data;
    Node right, left;
    Node(int data){
        this.right = null;
        this.data = data;
        this.left = null;
    }

    static void LevelOrder(Node root){
        Queue <Node> q = new LinkedList<Node>();
      if (root != null){  q.add(root);
      }
while (q.size() > 0){
    Node curr = q.poll();
    System.out.println(curr.data + " ");

if (curr.right != null){
    q.add(curr.right);
}
if (curr.left != null){
    q.add(curr.left);
}
}
System.out.println();
    }
}

public class LevelOrder2{
public static void main(String[]args){
    Node root = null;
    root = new Node(10);
    root.left = new Node(20);
    root.right = new Node(30);
    root.left.left = new Node(40);
    root.right.left = new Node(50);
    root.right.right = new Node(60);

    Node.LevelOrder(root);
}
}

    