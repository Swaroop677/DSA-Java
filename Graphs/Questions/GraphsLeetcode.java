package Graphs.Questions;
// Leetcode 207
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GraphsLeetcode {
    // course -> list of its prerequisites
    private Map<Integer, List<Integer>> preMap = new HashMap<>();
    // courses on the current DFS path
    private Set<Integer> visitSet = new HashSet<>();

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // every course starts with an empty prerequisite list
        for (int i = 0; i < numCourses; i++) {
            preMap.put(i, new ArrayList<>());
        }
        // fill in prerequisites
        for (int[] p : prerequisites) {
            int course = p[0];
            int prereq = p[1];
            preMap.get(course).add(prereq);
        }

        // run DFS from every course (graph may be disconnected)
        for (int c = 0; c < numCourses; c++) {
            if (!dfs(c)) {
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int course) {
        // base case 1: already on current path -> loop
        if (visitSet.contains(course)) {
            return false;
        }
        // base case 2: no prerequisites -> can be completed
        if (preMap.get(course).isEmpty()) {
            return true;
        }

        visitSet.add(course);                 // now visiting this course
        for (int pre : preMap.get(course)) {
            if (!dfs(pre)) {
                return false;                 // one bad prerequisite ruins it
            }
        }
        visitSet.remove(course);              // done visiting, remove from path
        preMap.get(course).clear();           // mark as completable (empty list)

        return true;
    }


    // Leetcode 802:Find Eventual Safe States
    //Medium

    class Solution {
        public List<Integer> eventualSafeNodes(int[][] graph) {
            int n = graph.length;
            int[] state = new int[n]; // 0 = unvisited, 1 = visiting, 2 = safe

            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (isSafe(i, graph, state)) {
                    result.add(i);
                }
            }
            return result;
        }

        private boolean isSafe(int node, int[][] graph, int[] state) {
            if (state[node] != 0) {
                return state[node] == 2;
            }

            state[node] = 1; // mark as visiting

            for (int next : graph[node]) {
                if (!isSafe(next, graph, state)) {
                    return false; // leads to a cycle; node stays marked 1 (unsafe)
                }
            }

            state[node] = 2; // all paths are safe
            return true;
        }
    }
}