package Assignment08.Question02;

import java.util.*;

public class Graph {
    private int vertexCount;
    private int edgeCount;
    private List<Integer>[] adjList;

    @SuppressWarnings("unchecked")
    public Graph(int vCount) {
        vertexCount = vCount;
        adjList = new List[vertexCount];
        for (int i = 0; i < vertexCount; i++)
            adjList[i] = new LinkedList<>();
    }

    public void accept(Scanner sc) {
        System.out.print("Enter edge count: ");
        edgeCount = sc.nextInt();
        System.out.println("Enter edges (src dest): ");
        for (int i = 0; i < edgeCount; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            adjList[src].add(dest);
            adjList[dest].add(src); // comment this for directed graph
        }
    }

    public void print() {
        System.out.println("Adjacency List:");
        for (int u = 0; u < vertexCount; u++) {
            System.out.print(u + " -> ");
            for (int v : adjList[u])
                System.out.print(v + " ");
            System.out.println();
        }
    }

    // ------------------------------------
    // DFS Traversal (Recursive)
    // ------------------------------------
    public void dfsTraversal(int start) {
        boolean[] visited = new boolean[vertexCount];
        System.out.print("DFS Traversal: ");
        dfsRec(start, visited);
        System.out.println();
    }

    private void dfsRec(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");
        for (int v : adjList[u])
            if (!visited[v])
                dfsRec(v, visited);
    }

    // ------------------------------------
    // BFS Traversal
    // ------------------------------------
    public void bfsTraversal(int start) {
        boolean[] visited = new boolean[vertexCount];
        Queue<Integer> q = new LinkedList<>();
        visited[start] = true;
        q.offer(start);

        System.out.print("BFS Traversal: ");
        while (!q.isEmpty()) {
            int u = q.poll();
            System.out.print(u + " ");

            for (int v : adjList[u]) {
                if (!visited[v]) {
                    visited[v] = true;
                    q.offer(v);
                }
            }
        }
        System.out.println();
    }
}
