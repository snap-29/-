// Класс для хранения вершины и расстояния в приоритетной очереди
class PriorityQueueNode implements Comparable<PriorityQueueNode> {
    int vertex;
    int distance;

    PriorityQueueNode(int vertex, int distance) {
        this.vertex = vertex;
        this.distance = distance;
    }

    @Override
    public int compareTo(PriorityQueueNode other) {
        return Integer.compare(this.distance, other.distance);
    }

    @Override
    public String toString() {
        return "Node{vertex=" + vertex + ", distance=" + distance + "}";
    }
}