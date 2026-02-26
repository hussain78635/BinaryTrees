import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left, right;

    Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }

    static void Level(Node root){
        Queue<Node> q = new LinkedList<Node>();
        if (root != null){
            q.add(root);
            q.add(null);

            while (q.size() > 1){
                Node curr = q.poll();

                if (curr == null){
                    System.out.println();
                    q.add(null);
                }else{
                    System.out.print(curr.data + " ");
                    if (curr.left != null){
                        q.add(curr.left);
                    }
                    if (curr.right != null){
                        q.add(curr.right);
                    }
                }
            }
        }
    }

    static void LevelOrder(Node root){
        Queue <Node> q = new LinkedList<Node>();
        if (root == null){  q.add(root);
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

    static int max(Node root){
        if (root == null){
            return -1;
        }else{
            int leftmax = max(root.left);
            int rightmax = max(root.right);
            return Math.max( Math.max(leftmax,rightmax), root.data);
        }
    }

    static void RightView(Node root){
        Queue<Node> q = new LinkedList<Node>();
        
        if (root != null){
            q.add(root);
        }
        while (q.size()>0){
            int count = q.size();
            for (int i=0;i<count;i++){
                Node curr = q.poll();
                if (i == count - 1){
                    System.out.print(curr.data + " ");
                }
                if (curr.left != null){
                    q.add(curr.left);
                }
                if (curr.right != null){
                    q.add(curr.right);
                }
            }
            System.out.println();
        }
    }
}
