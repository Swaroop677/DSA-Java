package Graphs;

import java.util.*;

public class Classroom {
    static class Edge {
        int src;
        int dest;
//        int wt;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
//            this.wt = w;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

//        graph[0].add(new Edge(0, 2, 2));
//
//        graph[1].add(new Edge(1, 2, 10));
//        graph[1].add(new Edge(1, 3, 0));
//
//        graph[2].add(new Edge(2, 0, 2));
//        graph[2].add(new Edge(2, 1, 10));
//        graph[2].add(new Edge(2, 3, -1));
//
//        graph[3].add(new Edge(3, 1, 0));
//        graph[3].add(new Edge(3, 2, -1));

        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 0));
    }

    public static boolean isCycleDirected(ArrayList<Edge> graph[], boolean vis[], int curr, boolean rec[]) {
        vis[curr] = true;
        rec[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (rec[e.dest]) { // cycle
                return true;
            } else if (!vis[e.dest]) {
                if (isCycleDirected(graph, vis, e.dest, rec)) {
                    return true;
                }
            }
        }

        rec[curr] = false;
        return false;
    }

    public static void main(String[] args) {
        int V = 4;

        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        boolean vis[] = new boolean[V];
        boolean rec[] = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                boolean isCycle = isCycleDirected(graph, vis, 0, rec);
                if (isCycle) {
                    System.out.println(isCycle);
                    break;
                }
            }
        }

//        // print 2's neighbours
//        for (int i = 0; i < graph[2].size(); i++) {
//            Edge e = graph[2].get(i);
//            System.out.println(e.dest + " , " + e.wt);
//        }
    }
}