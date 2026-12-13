//package Problems;
//
//import java.util.AbstractMap;
//import java.util.ArrayDeque;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.Map;
//import java.util.PriorityQueue;
//import java.util.Queue;
//import java.util.TreeMap;
//
//// 987. Vertical Order Traversal of a Binary Tree
////Hard
//public class verticalTrav {
//
//    public class TreeNode {
//      int val;
//      TreeNode left;
//      TreeNode right;
//      TreeNode() {}
//      TreeNode(int val) { this.val = val; }
//      TreeNode(int val, TreeNode left, TreeNode right) {
//          this.val = val;
//          this.left = left;
//          this.right = right;
//      }
//  }
//
//    // Video
//    public List<List<Integer>> verticalTraversal1(TreeNode node) {
//        List<List<Integer>> ans = new ArrayList<List<Integer>>();
//
//        if (node == null) {
//            return ans;
//        }
//        int col = 0;
//        Queue<Map.Entry<TreeNode, Integer>> queue = new ArrayDeque<>();
//        Map<Integer, ArrayList<Integer>> map = new HashMap<>();
//
//        queue.offer(new AbstractMap.SimpleEntry<>(node, col));
//
//        int min = 0;
//        int max = 0;
//
//        while (!queue.isEmpty()) {
//            Map.Entry<TreeNode, Integer> removed = queue.poll();
//            node = removed.getKey();
//            col = removed.getValue();
//
//            if (node != null) {
//                if (!map.containsKey(col)) {
//                    map.put(col, new ArrayList<Integer>());
//                }
//
//                map.get(col).add(node.val);
//
//                min = Math.min(min, col);
//                max = Math.max(max, col);
//
//                queue.offer(new AbstractMap.SimpleEntry<>(node.left, col-1));
//                queue.offer(new AbstractMap.SimpleEntry<>(node.right, col+1));
//            }
//        }
//        for (int i = min; i <= max; i++) {
//            ans.add(map.get(i));
//        }
//
//        return ans;
//    }
//
//    // Modified
//
//    class Pair {
//        TreeNode node;
//        int row, col;
//
//        Pair(TreeNode node, int row, int col) {
//            this.node = node;
//            this.row = row;
//            this.col = col;
//        }
//    }
//
//    public List<List<Integer>> verticalTraversal2(TreeNode root) {
//        List<List<Integer>> ans = new ArrayList<>();
//
//        if (root == null) return ans;
//
//        // col -> row -> minHeap(values)
//        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
//
//        Queue<Pair> queue = new ArrayDeque<>();
//        queue.offer(new Pair(root, 0, 0));
//
//        while (!queue.isEmpty()) {
//            Pair curr = queue.poll();
//
//            TreeNode node = curr.node;
//            int row = curr.row;
//            int col = curr.col;
//
//            map.putIfAbsent(col, new TreeMap<>());
//            map.get(col).putIfAbsent(row, new PriorityQueue<>());
//
//            map.get(col).get(row).offer(node.val);
//
//            if (node.left != null) {
//                queue.offer(new Pair(node.left, row + 1, col - 1));
//            }
//
//            if (node.right != null) {
//                queue.offer(new Pair(node.right, row + 1, col + 1));
//            }
//        }
//
//        // build answer
//        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {
//            List<Integer> list = new ArrayList<>();
//
//            for (PriorityQueue<Integer> pq : rows.values()) {
//                while (!pq.isEmpty()) {
//                    list.add(pq.poll());
//                }
//            }
//
//            ans.add(list);
//        }
//
//        return ans;
//    }
//
//
//    public List<List<Integer>> verticalTraversal(TreeNode root) {
//        // Final answer list.
//        List<List<Integer>> result = new ArrayList<>();
//
//        // If tree is empty, return empty list.
//        if (root == null) return result;
//
//        // Outer map: column -> inner map
//        // TreeMap keeps columns in sorted order from left to right.
//        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
//
//        // BFS queue.
//        Queue<NodeInfo> queue = new LinkedList<>();
//
//        // Root starts at row = 0, col = 0.
//        queue.offer(new NodeInfo(root, 0, 0));
//
//        // Standard BFS loop.
//        while (!queue.isEmpty()) {
//            // Remove one node from the queue.
//            NodeInfo current = queue.poll();
//
//            // Extract node, row, and col.
//            TreeNode node = current.node;
//            int row = current.row;
//            int col = current.col;
//
//            // If this column is not present, create it.
//            map.putIfAbsent(col, new TreeMap<>());
//
//            // If this row inside the column is not present, create it.
//            map.get(col).putIfAbsent(row, new PriorityQueue<>());
//
//            // Insert the node value into the min-heap for this (col, row).
//            map.get(col).get(row).offer(node.val);
//
//            // If left child exists, put it in queue with row + 1, col - 1.
//            if (node.left != null) {
//                queue.offer(new NodeInfo(node.left, row + 1, col - 1));
//            }
//
//            // If right child exists, put it in queue with row + 1, col + 1.
//            if (node.right != null) {
//                queue.offer(new NodeInfo(node.right, row + 1, col + 1));
//            }
//        }
//
//        // Build the answer from the sorted map.
//        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {
//            List<Integer> columnList = new ArrayList<>();
//
//            // Traverse rows in increasing order.
//            for (PriorityQueue<Integer> pq : rows.values()) {
//                // If multiple nodes are at same row and column,
//                // poll values in increasing order.
//                while (!pq.isEmpty()) {
//                    columnList.add(pq.poll());
//                }
//            }
//
//            // Add this column to final answer.
//            result.add(columnList);
//        }
//
//        return result;
//    }
//}
