import java.util.*;
public class BFS{

    static class edge{
        int source;
        int dest;
        int weight;

        edge(int source, int dest, int weight){
            this.source = source;
            this.dest = dest;
            this.weight = weight;
        }
    }

    public static ArrayList<edge> [] crateGraph(int nodes){

        ArrayList<edge> [] graph = new ArrayList[nodes];

        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        graph[0].add(new edge(0, 1, 1));
        graph[0].add(new edge(0, 2, 1));

        graph[1].add(new edge(1, 0, 1));
        graph[1].add(new edge(1, 3, 1));

        graph[2].add(new edge(2, 0, 1));
        graph[2].add(new edge(2, 4, 1));

        graph[3].add(new edge(3, 1, 1));
        graph[3].add(new edge(3, 4, 1));
        graph[3].add(new edge(3, 5, 1));

        graph[4].add(new edge(4, 3, 1));
        graph[4].add(new edge(4, 2, 1));
        graph[4].add(new edge(4, 5, 1));

        graph[5].add(new edge(5, 3, 1));
        graph[5].add(new edge(5, 4, 1));
        graph[5].add(new edge(5, 6, 1));

        graph[6].add(new edge(6, 5, 1));

        return graph;

    }

    public static void bfSearch(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(0);
        
        while (!queue.isEmpty()) {
            int current = queue.remove();
            if (!visited[current]) {
                System.out.print(current + " ");
                visited[current] = true;
                for(int i = 0; i < graph[current].size(); i++){
                    edge e = graph[current].get(i);
                    queue.add(e.dest);
                }
            }
        }
        
    }
    public static void main(String[] args) {
        int nodes = 7;
        ArrayList<edge> [] graph = crateGraph(nodes);
        bfSearch(graph);
    }
}