import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Collections;

// Класс реализации алгоритма Дейкстры
class DijkstraAlgorithm {

    // Класс для хранения результатов алгоритма Дейкстры
    public static class DijkstraResult {
        public int[] distances;
        public int[] predecessors;

        public DijkstraResult(int[] distances, int[] predecessors) {
            this.distances = distances;
            this.predecessors = predecessors;
        }
    }

    // Основной метод алгоритма Дейкстры
    public static DijkstraResult findShortestPaths(Graph graph, int source) {
        int n = graph.getNumberOfVertices();

        // Массив для хранения кратчайших расстояний
        int[] distances = new int[n];
        // Массив для хранения предшественников (для восстановления пути)
        int[] predecessors = new int[n];
        // Множество посещенных вершин
        boolean[] visited = new boolean[n];

        // Инициализация
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(predecessors, -1);
        distances[source] = 0;

        // Приоритетная очередь для выбора вершины с минимальным расстоянием
        PriorityQueue<PriorityQueueNode> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(new PriorityQueueNode(source, 0));

        while (!priorityQueue.isEmpty()) {
            // Извлекаем вершину с минимальным расстоянием
            PriorityQueueNode currentNode = priorityQueue.poll();
            int currentVertex = currentNode.vertex;

            // Если вершина уже обработана, пропускаем
            if (visited[currentVertex]) {
                continue;
            }

            visited[currentVertex] = true;

            // Обрабатываем всех соседей текущей вершины
            for (GraphEdge edge : graph.getAdjacentEdges(currentVertex)) {
                int neighbor = edge.targetNode;
                int weight = edge.weight;

                // Если сосед еще не посещен
                if (!visited[neighbor]) {
                    int newDistance = distances[currentVertex] + weight;

                    // Если найден более короткий путь
                    if (newDistance < distances[neighbor]) {
                        distances[neighbor] = newDistance;
                        predecessors[neighbor] = currentVertex;
                        // Добавляем обновленную вершину в очередь
                        priorityQueue.offer(new PriorityQueueNode(neighbor, newDistance));
                    }
                }
            }
        }

        return new DijkstraResult(distances, predecessors);
    }

    // Восстановление кратчайшего пути
    public static List<Integer> getShortestPath(int target, int[] predecessors) {
        List<Integer> path = new ArrayList<>();

        // Если пути не существует
        if (predecessors[target] == -1) {
            return path;
        }

        // Восстанавливаем путь от конечной вершины к начальной
        int current = target;
        while (current != -1) {
            path.add(current);
            current = predecessors[current];
        }

        // Разворачиваем путь, чтобы он был от начала к концу
        Collections.reverse(path);
        return path;
    }
}