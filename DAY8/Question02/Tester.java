package Assignment08.Question02;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        Graph g = new Graph(v);
        g.accept(sc);
        g.print();

        System.out.print("Enter start vertex for traversals: ");
        int start = sc.nextInt();

        g.dfsTraversal(start);
        g.bfsTraversal(start);

        sc.close();
    }
}

