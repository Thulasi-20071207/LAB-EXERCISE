import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
class Node<T> {
 T data;
 Node<T> left, right;
 public Node(T data) {
 this.data = data;
 left = right = null;
 }
}
class BinaryTree<T> {
 Node<T> root;
 public BinaryTree() {
 root = null;
 }
 public void preorder(Node<T> node) {
 if (node == null)
 return;
 System.out.print(node.data + " ");
 preorder(node.left);
 preorder(node.right);
 }
 public void levelOrder() {
 if (root == null) {
 System.out.println("Tree is empty");
 return;
 }
 Queue<Node<T>> queue = new LinkedList<>();
 queue.add(root);
 while (!queue.isEmpty()) {
 Node<T> current = queue.poll();
 System.out.print(current.data + " ");
 if (current.left != null)
 queue.add(current.left);
 if (current.right != null)
 queue.add(current.right);
 }
 }
}
public class Generic {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter Test Case Number (1 to 10): ");
 int choice = sc.nextInt();
 BinaryTree<String> tree = new BinaryTree<>();
 switch (choice) {
 case 1:
 case 2:
 tree.root = new Node<>("10");
 tree.root.left = new Node<>("5");
 tree.root.right = new Node<>("20");
 break;
 case 3:
 tree.root = new Node<>("10");
 tree.root.left = new Node<>("5");
 tree.root.right = new Node<>("20");
 tree.root.left.left = new Node<>("2");
 tree.root.left.right = new Node<>("8");
 break;
 case 4:
 tree.root = new Node<>("100");
 break;
 case 5:
 tree.root = new Node<>("30");
 tree.root.left = new Node<>("20"); tree.root.left.left = new Node<>("10");
 break;
 case 6:
 tree.root = new Node<>("10");
 tree.root.right = new Node<>("20");
 tree.root.right.right = new Node<>("30");
 break;
 case 7:
 tree.root = null;
 break;
 case 8:
 tree.root = new Node<>("M");
 tree.root.left = new Node<>("B");
 tree.root.right = new Node<>("X");
 break;
 case 9:
 tree.root = new Node<>("D");
 tree.root.left = new Node<>("B");
 tree.root.right = new Node<>("F");
 break;
 case 10:
 tree.root = new Node<>("1");
 tree.root.left = new Node<>("2");
 tree.root.right = new Node<>("3");
 tree.root.left.left = new Node<>("4");
 tree.root.left.right = new Node<>("5");
 tree.root.right.left = new Node<>("6");
 tree.root.right.right = new Node<>("7");
 break;
 default:
 System.out.println("Invalid test case selection.");
 sc.close();
 return;
 }
 System.out.print("Preorder (DFS) = ");
 tree.preorder(tree.root);
 System.out.println();
 System.out.print("Level Order (BFS) = ");
 tree.levelOrder();
 System.out.println();
 System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
 System.out.println("Name : "G.thulasi");
 System.out.println("Roll no : 2117250020485");
 System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
 sc.close();
 }
}
