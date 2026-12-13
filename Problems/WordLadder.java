//package Problems;
//
//import javax.swing.tree.TreeNode;
//import java.beans.IntrospectionException;
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.PriorityQueue;
//import java.util.Queue;
//import java.util.Set;
//
//public class WordLadder {
//    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
//        Set<String> wordSet = new HashSet<>(wordList);
//
//        if (!wordList.contains(endWord)) {
//            return 0;
//        }
//
//        Set<String> visited = new HashSet<>();
//        Queue<String> q = new LinkedList<>();
//        q.offer(beginWord);
//        visited.add(beginWord);
//        int length = 0;
//
//        while (!q.isEmpty()) {
//            int size = q.size();
//            length++;
//
//            for (int i = 0; i < size; i++) {
//                String current = q.poll();
//
//                for (int j = 0; j < current.length(); j++) {
//                    char[] temp = current.toCharArray();
//
//                    for (char ch = 'a'; ch <= 'z'; ch++) {
//                        temp[j] = ch;
//                        String newWord = new String(temp);
//                        if (newWord.equals(endWord)) {
//                            return length + 1;
//                        }
//
//                        if (wordSet.contains(newWord) && !visited.contains(newWord)) {
//                            q.offer(newWord);
//                            visited.add(newWord);
//                        }
//                    }
//                }
//            }
//        }
//        return 0;
//    }
//
//
//    public boolean findTarget(TreeNode root, int k) {
//        HashSet<Integer> set = new HashSet<>();
//        return helper(root, k, set);
//    }
//
//    private boolean helper(TreeNode node, int k, HashSet<Integer> set) {
//        if (node == null) {
//            return false;
//        }
//        if (set.contains(k - node.val)) {
//            return true;
//        }
//
//        set.add(node.val);
//        return helper(node.left, k, set) || helper(node.right, k, set);
//    }
//
//
//    // 230. Kth Smallest Element in a BST
//    //Medium
//    public int kthSmallest(TreeNode root, int k) {
//        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
//        helper(root, minHeap, k);
//
//        // remove k elements
//        int ans = 0;
//        for (int i = 0; i < k; i++) {
//            ans = minHeap.poll();
//        }
//        return ans;
//    }
//
//    private void helper(TreeNode node, PriorityQueue<Integer> minHeap, int k) {
//        if (node == null) {
//            return;
//        }
//
//        helper(node.left, minHeap, k);
//        minHeap.offer(node.val);
//        helper(node.right, minHeap, k);
//    }
//
//
//    // Without using Heaps faster and simpler
//    private int k;
//    private int ans;
//    public int kthSmallest(TreeNode root, int k) {
//        this.k = k;
//        helper(root);
//        return ans;
//    }
//
//    private void helper(TreeNode node, PriorityQueue<Integer> minHeap, int k) {
//        if (node == null) {
//            return;
//        }
//
//        helper(node.left);
//        k--;
//        if (k == 0) {
//            ans = node.val;
//            return;
//        }
//        helper(node.right);
//    }
//}
