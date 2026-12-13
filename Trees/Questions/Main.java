//package Trees.Questions;
//
//import OOP.access.A;
//import abstractDemo.Parent;
//
//import javax.swing.tree.TreeNode;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Deque;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.ListIterator;
//import java.util.Queue;
//import java.util.Stack;
//
//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Hello");
//    }
//
//    // 102. Binary Tree Level Order Traversal
//    public List<List<Integer>> levelOrder(TreeNode root) {
//        List<List<Integer>> result = new ArrayList<>();
//
//        if (root == null) {
//            return result;
//        }
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//        while (!queue.isEmpty()) {
//            int levelSize = queue.size();
//            List<Integer> currentLevel = new ArrayList<>();
//            for (int i = 0; i < levelSize; i++) {
//                TreeNode currentNode = queue.poll();
//                currentLevel.add(currentNode.val);
//                if (currentNode.left != null) {
//                    queue.offer(currentNode.left);
//                }
//                if (currentNode.right != null) {
//                    queue.offer(currentNode.right);
//                }
//            }
//            result.add(currentLevel);
//        }
//
//        return result;
//    }
//
//    public TreeNode findSuccessor(TreeNode root, int key) {
//        if (root == null) {
//            return null;
//        }
//
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//
//        while (!queue.isEmpty()) {
//            List<List<Integer>> currentLevel = new ArrayList<>();
//                TreeNode currentNode = queue.poll();
//                currentLevel.add(currentNode.val);
//                if (currentNode.left != null) {
//                    queue.offer(currentNode.left);
//                }
//                if (currentNode.right != null) {
//                    queue.offer(currentNode.right);
//                }
//                if (currentNode.val = key) {
//                    break;
//                }
//        }
//        return queue.peek();
//    }
//
//    // 103. Binary Tree Zigzag Level Order Traversal
//    public List<List<Integer>> levelOrder(TreeNode root) {
//        List<List<Integer>> result = new ArrayList<>();
//
//        if (root == null) {
//            return result;
//        }
//        Deque<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//
//        boolean reverse = false;
//
//        while (!queue.isEmpty()) {
//            int levelSize = queue.size();
//            List<Integer> currentLevel = new ArrayList<>(levelSize);
//            for (int i = 0; i < levelSize; i++) {
//
//                if (!reverse) {
//                    TreeNode currentNode = queue.pollFirst();
//                    currentLevel.add(currentNode.val);
//                    if (currentNode.left != null) {
//                        queue.addLast(currentNode.left);
//                    }
//                    if (currentNode.right != null) {
//                        queue.addLast(currentNode.right);
//                    }
//                } else {
//                   TreeNode currentNode = queue.pollBack();
//                    currentLevel.add(currentNode.val);
//                    if (currentNode.right != null) {
//                        queue.addFirst(currentNode.right);
//                    }
//                    if (currentNode.left != null) {
//                        queue.addFirst(currentNode.left);
//                    }
//                }
//            }
//            reverse = !reverse;
//            result.add(currentLevel);
//        }
//        return result;
//    }
//
//    // 116. Populating Next Right Pointers in Each Node
//    public Node connect(Node root) {
//        if (root == null) {
//            return null;
//        }
//
//        Node leftMost = root;
//        while (leftMost.left != null) {
//            Node current = leftMost;
//            while (current != null) {
//                current.left.next = current.right;
//                if (current.next != null) {
//                    current.right.next = current.next.left;
//                }
//                current = current.next;
//            }
//            leftMost = leftMost.left;
//        }
//        return root;
//    }
//
//    // 199. Binary Tree Right Side View
//    public List<Integer> rightSideView(TreeNode root) {
//        List<Integer> result = new ArrayList<>();
//
//        if (root == null) {
//            return result;
//        }
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//
//        while (!queue.isEmpty()) {
//            int levelSize = queue.size();
//            for (int i = 0; i < levelSize; i++) {
//                TreeNode currentNode = queue.poll();
//
//                if (i == levelSize - 1) {
//                    result.add(currentNode.value);
//                }
//                if (currentNode.left != null) {
//                    queue.offer(currentNode.left);
//                }
//                if (currentNode.right != null) {
//                    queue.offer(currentNode.right);
//                }
//            }
//        }
//        return result;
//    }
//
//    // 993. Cousins in Binary Tree
//    public boolean isCousins(TreeNode root, int x, int y) {
//        TreeNode xx = findNode(root, x);
//        TreeNode yy = findNode(root, y);
//
//        return(
//                (level(root, xx, 0) == level(root, yy, 0) && (!isSibling(root, xx, yy)))
//                );
//    }
//
//    TreeNode findNode(TreeNode node, int x) {
//        if (node == null) {
//            return null;
//        }
//        if (node.val == x) {
//            return node;
//        }
//        TreeNode n = findNode(node.left, x);
//        if (n != null) {
//            return n;
//        }
//        return findNode(node.right, x);
//    }
//
//    boolean isSibling (TreeNode node, TreeNode x, TreeNode y) {
//        if (node == null) {
//            return false;
//        }
//
//        return (
//                (node.left == x && node.right == y) || (node.left == y && node.right == x)
//                        || isSibling(node.left, x, y) || isSibling(node.right, x, y)
//                );
//    }
//
//    int level(TreeNode node, TreeNode x, int lev) {
//        if (node == null) {
//            return 0;
//        }
//
//        if (node == x) {
//            return lev;
//        }
//
//        int l = level(node.left, x, lev+1);
//        if (l != 0) {
//            return l;
//        }
//        return level(node.right, x, y);
//    }
//
//    // 101. Symmetric Tree
//    public boolean isSymmetric(TreeNode root) {
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.add(root.left);
//        queue.add(root.right);
//
//        while(!queue.isEmpty()) {
//            TreeNode left = queue.poll();
//            TreeNode right = queue.poll();
//
//            if (left == null && right == null) {
//                continue;
//            }
//            if (left == null || right == null) {
//                return false;
//            }
//            if (left.val != right.val) {
//                return false;
//            }
//
//            queue.add(left.left);
//            queue.add(right.right);
//            queue.add(left.right);
//            queue.add(right.left);
//        }
//        return true;
//    }
//
//    // 543. Diameter of Binary Tree
//    int diameter = 0;
//    public int diameterOfBinaryTree(TreeNode root) {
//        height(root);
//        return diameter - 1;
//    }
//    int height(TreeNode node) {
//        if (node == null) {
//            return 0;
//        }
//
//        int leftHeight = height(node.left);
//        int rightHeight = height(node.right);
//
//        int dia = leftHeight + rightHeight + 1;
//        diameter = Math.max(diameter, dia);
//
//        return Math.max(leftHeight, rightHeight) + 1;
//    }
//
//    // 226. Invert Binary Tree
//    public TreeNode invertTree(TreeNode root) {
//        if (root == null) {
//            return null;
//        }
//
//        TreeNode left = invertTree(root.left);
//        TreeNode right = invertTree(root.right);
//
//        root.left = right;
//        root.right = left;
//
//        return root;
//    }
//
//    // 104. Maximum Depth of Binary Tree
//    public int maxDepth(TreeNode root) {
//        if (node == null) {
//            return 0;
//        }
//
//        int left = maxDepth(node.left);
//        int right = maxDepth(node.right);
//
//        return Math.max(left, right) + 1;
//    }
//
//    // 108. Convert Sorted Array to Binary Search Tree
//    public TreeNode sortedArrayToBST(int[] nums) {
//
//    }
//
//    // 114. Flatten Binary Tree to Linked List
//    //Medium
//    public void flatten(TreeNode root) {
//        TreeNode current = root;
//        while (current != null) {
//            if (current.left != null) {
//                TreeNode temp = current.left;
//                while (temp.right != null) {
//                    temp = temp.right;
//                }
//
//                temp.right = current.right;
//                current.right = current.left;
//                current.left = null;
//            }
//            current = current.right;
//        }
//    }
//
//    // 98. Validate Binary Search Tree
//    //Medium
//    public boolean isValidBST(TreeNode root) {
//        return helper(root, null, null);
//    }
//
//    public boolean helper(TreeNode node, Integer low, Integer high) {
//        if (node == null) {
//            return true;
//        }
//
//        if (low != null && node.val <= low) {
//            return false;
//        }
//
//        if (high != null && node.val >= high) {
//            return false;
//        }
//
//        boolean leftTree = helper(node.left, low, node.val);
//        boolean rightTree = helper(node.right, node.val, high);
//
//        return leftTree && rightTree;
//    }
//
//    // 236. Lowest Common Ancestor of a Binary Tree
//    //Medium
//    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//        if (root == null) {
//            return null;
//        }
//
//        if (root == p || root == q) {
//            return root;
//        }
//
//        TreeNode left = lowestCommonAncestor(root.left, p, q);
//        TreeNode right = lowestCommonAncestor(root.right, p, q);
//
//        if (left != null && right != null) {
//            return root;
//        }
//
//        return left == null ? right : left;
//    }
//
//    // 230. Kth Smallest Element in a BST
//    //Medium
//    int count = 0;
//    public int kthSmallest(TreeNode root, int k) {
//        return helper(root, k).val;
//    }
//    public TreeNode helper(TreeNode root, int k) {
//        if (root == null) {
//            return null;
//        }
//
//        TreeNode left = kthSmallest(root.left, k);
//
//        if (left != null) {
//            return left;
//        }
//        count++;
//
//        if (count == k) {
//            return root;
//        }
//        return kthSmallest(root.right, k);
//    }
//
//    // 105. Construct Binary Tree from Preorder and Inorder Traversal
//    //Medium
//    public TreeNode buildTree(int[] preorder, int[] inorder) {
//        if (preorder.length == 0) {
//            return null;
//        }
//        int r = preorder[0];
//        int index = 0;
//
//        for (int i = 0; i < inorder.length; i++) {
//            if (inorder[i] == r) {
//                index = i;
//            }
//        }
//
//        TreeNode node = new TreeNode(r);
//
//        node.left = buildTree(Arrays.copyOfRange(preorder, 1, index + 1), Arrays.copyOfRange(inorder, 0, index));
//        node.right = buildTree(Arrays.copyOfRange(preorder,  index + 1, preorder.length), Arrays.copyOfRange(inorder, index + 1, inorder.length));
//
//        return node;
//    }
//
//    // 112. Path Sum
//    //Easy
//    public boolean hasPathSum(TreeNode root, int targetSum) {
//        if (root == null) {
//            return false;
//        }
//
//        if (root.val == sum && root.left == null && root.right == null) {
//            return true;
//        }
//
//        return hasPathSum(root.left, sum-root.val) || hasPathSum(root.right, sum - root.val);
//    }
//
//    // 129. Sum Root to Leaf Numbers
//    //Medium
//    public int sumNumbers(TreeNode root) {
//        return helper(root, 0);
//    }
//    int helper(TreeNode node, int sum) {
//        if (node == null) {
//            return 0;
//        }
//        sum = sum * 10 + node.val;
//        if (node.left == null && node.right == null) {
//            return sum;
//        }
//        return helper(node.left, sum) + helper(node.right, sum);
//    }
//
//    //124. Binary Tree Maximum Path Sum
//    //Hard
//    int ans = Integer.MIN_VALUE;
//    public int maxPathSum(TreeNode root) {
//        helper(root);
//        return ans;
//    }
//    int helper(TreeNode node) {
//        if (node == null) {
//            return 0;
//        }
//
//        int left = helper(node.left);
//        int right = helper(node.right);
//
//        left = Math.max(0, left);
//        right = Math.max(0, right);
//
//        int pathSum = left + right + node.val;
//
//        ans = Math.max(ans, pathSum);
//
//        return Math.max(left, right) + node.val;
//    }
//
//    // Q.1
//    boolean findPath(Node node, int[] arr){
//        if (node == null) {
//            return arr.length == 0;
//        }
//        return helper(node, arr, 0);
//    }
//    boolean helper(Node node, int[] arr, int index) {
//        if (node == null) {
//            return false;
//        }
//
//        if (index >= arr.length || node.val != arr[index]) {
//            return false;
//        }
//
//        if (node.left == null || node.right == null && index = arr.length - 1) {
//            return true;
//        }
//
//        return helper(node.left, arr, index + 1) || helper(node.right, arr, index + 1);
//    }
//
//    // Q.2
//    int countPaths(Node node, int sum) {
//        List<Integer> path = new ArrayList<>();
//        return helper(node, sum, path);
//    }
//
//    int helper(Node node, int sum, List<Integer>  path) {
//        if (node == null) {
//            return 0;
//        }
//        path.add(node.val);
//        int count = 0;
//        int s = 0;
//        // how many paths I can make
//        ListIterator<Integer> itr = path.listIterator(path.size());
//        while (itr.hasPrevious()) {
//            s += itr.previous();
//
//            if (s == sum) {
//                count++;
//            }
//        }
//
//        count += helper(node.left, s, path) + helper(node.right, sum, path);
//
//        // backtrack
//        path.remove(path.size() - 1);
//        return count;
//    }
//
//    // Q.3)
//    // put in a list
//
//    List<List<Integer>> findPaths(Node node, int sum) {
//        List<List<Integer>> paths = new ArrayList<>();
//        List<Integer> path = new LinkedList<>();
//        helper(node, sum, path);
//        return paths;
//    }
//    void helper(Node node, int sum, List<Integer>  path, List<List<Integer>> paths) {
//        if (node == null) {
//            return 0;
//        }
//        path.add(node.val);
//        if (node.val == sum && node.left == null && node.right == null) {
//            paths.add(new ArrayList<>(path));
//        } else {
//            helper(node.left, sum - node.val, path, paths);
//            helper(node.right, sum - node.val, path, paths);
//        }
//
//        // backtrack
//        path.remove(path.size() - 1);
//    }
//    // Space and Time:O(nlogn)
//
//
//
//    // dfs using stack
//    void dfsStack(Node node) {
//        if (node == null) {
//            return;
//        }
//        Stack<Node> stack = new Stack<Node>();
//        stack.push(node);
//
//        while(!stack.isEmpty()) {
//            Node removed = stack.pop();
//            System.out.println(removed.val + " ");
//            if (removed.right != null) {
//                stack.push(removed.right);
//            }
//            if (removed.left != null) {
//                stack.push(removed.left);
//            }
//        }
//    }
//}
//
//
//
//
//
//
//
//
