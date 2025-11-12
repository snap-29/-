import java.util.List;

interface Graph {
    int getNumberOfVertices();
    List<GraphEdge> getAdjacentEdges(int vertex);
}

class GraphEdge {
    int targetNode;
    int weight;

    GraphEdge(int targetNode, int weight) {
        this.targetNode = targetNode;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "->" + targetNode + "(" + weight + ")";
    }
}