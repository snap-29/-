import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

// Класс графа на основе списка смежности
class AdjacencyListGraph implements Graph {
    private final List<List<GraphEdge>> adjacencyList;
    private final int numberOfVertices;

    public AdjacencyListGraph(int numberOfVertices) {
        this.numberOfVertices = numberOfVertices;
        this.adjacencyList = new ArrayList<>();

        for (int i = 0; i < numberOfVertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    // Добавление направленного ребра
    public void addDirectedEdge(int source, int target, int weight) {
        if (source >= 0 && source < numberOfVertices &&
                target >= 0 && target < numberOfVertices) {
            adjacencyList.get(source).add(new GraphEdge(target, weight));
        }
    }

    // Добавление ненаправленного ребра
    public void addUndirectedEdge(int node1, int node2, int weight) {
        addDirectedEdge(node1, node2, weight);
        addDirectedEdge(node2, node1, weight);
    }

    @Override
    public int getNumberOfVertices() {
        return numberOfVertices;
    }

    @Override
    public List<GraphEdge> getAdjacentEdges(int vertex) {
        if (vertex >= 0 && vertex < numberOfVertices) {
            return adjacencyList.get(vertex);
        }
        return Collections.emptyList();
    }

    // Вывод графа для отладки
    public void printGraph() {
        System.out.println("Граф (список смежности):");
        for (int i = 0; i < numberOfVertices; i++) {
            System.out.print("Вершина " + i + ": ");
            for (GraphEdge edge : adjacencyList.get(i)) {
                System.out.print(edge + " ");
            }
            System.out.println();
        }
    }
}