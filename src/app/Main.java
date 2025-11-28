package app;

import graph.GraphUtils;
import graph.Edge;
import tsp.TSPSolver;
import util.FastScanner;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);

        System.out.println("==============================================");
        System.out.println("      SISTEMA DE ROTEIRIZAÇÃO OTIMIZADA");
        System.out.println("==============================================");
        System.out.println("Este programa calcula a menor distância para");
        System.out.println("visitar todas as lojas e retornar para a casa.");
        System.out.println("OBS: A casa é sempre o vértice 0.\n");

        System.out.print("Digite a quantidade de casos de teste (T): ");
        int T = fs.nextInt();
        StringBuilder out = new StringBuilder();

        while (T-- > 0) {

            System.out.println("\n----------------------------------------------");
            System.out.println(" NOVO CASO DE TESTE ");
            System.out.println("----------------------------------------------");

            System.out.print("Digite a quantidade de vértices (N): ");
            int N = fs.nextInt();

            System.out.print("Digite a quantidade de arestas (M): ");
            int M = fs.nextInt();

            List<Edge>[] adj = new ArrayList[N];
            for (int i = 0; i < N; i++) adj[i] = new ArrayList<>();

            System.out.println("\nAgora informe as arestas no formato:");
            System.out.println("x y d   (ex: 0 1 7)");
            System.out.println("Uma aresta por linha:");

            for (int i = 0; i < M; i++) {
                System.out.print("Aresta " + (i + 1) + ": ");
                int x = fs.nextInt(), y = fs.nextInt(), d = fs.nextInt();
                adj[x].add(new Edge(y, d));
                adj[y].add(new Edge(x, d));
            }

            System.out.print("\nDigite a quantidade de lojas (S): ");
            int S = fs.nextInt();

            int[] stores = new int[S];
            System.out.println("Digite os vértices das lojas:");
            for (int i = 0; i < S; i++) {
                System.out.print("Loja " + (i + 1) + ": ");
                stores[i] = fs.nextInt();
            }

            System.out.println("\nProcessando menor rota possível...");
            TSPSolver solver = new TSPSolver(adj, stores);
            long ans = solver.solve();

            System.out.println("→ Menor distância encontrada: " + ans + "\n");
            out.append(ans).append("\n");
        }

        System.out.println("\n==============================================");
        System.out.println("RESULTADOS FINAIS");
        System.out.println("==============================================");
        System.out.print(out.toString());
    }
}
