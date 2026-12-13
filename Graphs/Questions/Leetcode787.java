package Graphs.Questions;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Leetcode787 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input format:
        // n m
        // m lines of: from to price
        // src dst K
        int n = sc.nextInt();          // number of cities (0 to n-1)
        int m = sc.nextInt();          // number of flights

        // flights[i] = {from, to, price}
        int[][] flights = new int[m][3];
        for (int i = 0; i < m; i++) {
            flights[i][0] = sc.nextInt();  // from city
            flights[i][1] = sc.nextInt();  // to city
            flights[i][2] = sc.nextInt();  // price of this flight
        }

        int src = sc.nextInt();        // starting city
        int dst = sc.nextInt();        // destination city
        int K = sc.nextInt();          // max number of stops allowed

        Solution obj = new Solution();
        System.out.println(obj.findCheapestPrice(n, flights, src, dst, K));
    }

    // Represents one outgoing flight from a city.
    // first = destination city, second = price of the flight
    static class Pair {
        int first;
        int second;

        public Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    // Represents one BFS state.
    // first = stops (flights taken so far)
    // second = node (current city)
    // third = cost (total price paid to reach this city)
    static class Tuple {
        int first, second, third;

        Tuple(int first, int second, int third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }
    }

    static class Solution {
        public int findCheapestPrice(int n, int flights[][], int src, int dst, int K) {

            // ---------- Step 1: Build the adjacency list ----------
            // adj.get(u) holds every flight leaving city u as Pair(destination, price)
            ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());   // one empty list per city
            }
            int m = flights.length;
            for (int i = 0; i < m; i++) {
                // flights[i] = {from, to, price}
                adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));
            }

            // ---------- Step 2: Set up the queue and dist array ----------
            // A plain FIFO queue processes states level by level,
            // i.e. all states with 0 flights, then 1 flight, then 2, ...
            Queue<Tuple> q = new LinkedList<>();
            // State format: (stops, node, cost)
            // Start at src with 0 flights taken and 0 cost
            q.add(new Tuple(0, src, 0));

            // dist[i] = cheapest cost found so far to reach city i
            // 1e9 acts as "infinity" (not reached yet)
            int[] dist = new int[n];
            for (int i = 0; i < n; i++) {
                dist[i] = (int) (1e9);
            }
            dist[src] = 0;   // reaching the source costs nothing

            // ---------- Step 3: BFS ----------
            while (!q.isEmpty()) {
                // Take the front state off the queue
                Tuple it = q.peek();
                q.remove();

                // Unpack the state
                int stops = it.first;   // flights taken so far
                int node = it.second;   // current city
                int cost = it.third;    // price paid so far

                // K stops allows at most K+1 flights.
                // If we have already used K+1 flights, we cannot fly any further.
                if (stops > K) continue;

                // Try every flight leaving the current city
                for (Pair iter : adj.get(node)) {
                    int adjNode = iter.first;   // city this flight lands in
                    int edW = iter.second;      // price of this flight

                    // Only continue if this route reaches adjNode CHEAPER
                    // than any route found before.
                    // (stops <= K is always true here because of the check above)
                    if (cost + edW < dist[adjNode] && stops <= K) {
                        // Record the new best cost for adjNode
                        dist[adjNode] = cost + edW;

                        // Push the new state: one more flight used, new city, new cost
                        q.add(new Tuple(stops + 1, adjNode, cost + edW));
                    }
                }
            }

            // ---------- Step 4: Return the answer ----------
            // If dst still holds the infinity value, it was never reached
            // within the allowed number of stops.
            if (dist[dst] == (int) (1e9)) return -1;
            return dist[dst];
        }
    }
}