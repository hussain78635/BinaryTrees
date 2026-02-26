class MaxOfTree{
    public static void main(String[]args){
        Node root = new Node(10);
        root.left = new Node(20);
    root.right = new Node(30);
    root.left.left = new Node(25);
    root.left.right = new Node(35);
    root.right.left = new Node(45);
    root.right.right = new Node(50);

        System.out.println(Node.max(root));
    }
}