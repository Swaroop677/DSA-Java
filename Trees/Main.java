package Trees;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        BinaryTree tree = new BinaryTree();
//        tree.populate(scanner);
//        tree.prettyDisplay();
//        System.out.print("PreOrder Traversal :");
//        tree.preOrder();
//        System.out.print("\nInOrder Traversal :");
//        tree.inOrder();
//        System.out.println("\nPostOrder Traversal :");
//        tree.postOrder();

//        BST tree = new BST();
//        int[] nums = {5, 2, 7, 1, 4, 6, 9, 8, 3, 10};
//        tree.populate(nums);
//        tree.display();
//        AVL tree = new AVL();
//
//        for (int i = 0; i < 1000; i++) {
//            tree.insert(i);
//        }
//
//        System.out.println(tree.height());

        int[] arr = {3, 8, 6, 7, -2, -8, 4, 9};
        SegmentTree tree = new SegmentTree(arr);
//        tree.display();

        System.out.println(tree.query(1, 6));
    }
}