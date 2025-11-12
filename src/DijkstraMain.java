import java.util.List;

// Главный класс для тестирования алгоритма Дейкстры
public class DijkstraMain {
    public static void main(String[] args) {
        // Создаем граф с 5 вершинами
        AdjacencyListGraph graph = new AdjacencyListGraph(5);

        // Добавляем ребра согласно заданию
        graph.addDirectedEdge(0, 1, 4);
        graph.addDirectedEdge(0, 2, 2);
        graph.addDirectedEdge(1, 2, 1);
        graph.addDirectedEdge(1, 3, 5);
        graph.addDirectedEdge(2, 3, 8);
        graph.addDirectedEdge(2, 4, 10);
        graph.addDirectedEdge(3, 4, 2);

        // Выводим граф для проверки
        graph.printGraph();
        System.out.println();

        // Запускаем алгоритм Дейкстры из вершины 0
        int source = 0;
        DijkstraAlgorithm.DijkstraResult result =
                DijkstraAlgorithm.findShortestPaths(graph, source);

        int[] distances = result.distances;
        int[] predecessors = result.predecessors;

        // Выводим результаты
        System.out.println("Кратчайшие пути из вершины " + source + ":");
        System.out.println("Вершина\tРасстояние\tПуть");

        for (int i = 0; i < graph.getNumberOfVertices(); i++) {
            List<Integer> path = DijkstraAlgorithm.getShortestPath(i, predecessors);

            if (distances[i] == Integer.MAX_VALUE) {
                System.out.println(i + "\tНет пути\t-");
            } else {
                System.out.println(i + "\t" + distances[i] + "\t\t" + path);
            }
        }

        // Особое внимание для вершины 4
        System.out.println("\n=== Подробно для вершины 4 ===");
        System.out.println("Кратчайшее расстояние: " + distances[4]);
        System.out.println("Маршрут: " + DijkstraAlgorithm.getShortestPath(4, predecessors));

        // Проверка вычислений
        System.out.println("\n=== Проверка вычислений ===");
        System.out.println("Путь 0->1->3->4: " + (4 + 5 + 2) +
                " (0->1=" + 4 + ", 1->3=" + 5 + ", 3->4=" + 2 + ")");
        System.out.println("Путь 0->2->3->4: " + (2 + 8 + 2) +
                " (0->2=" + 2 + ", 2->3=" + 8 + ", 3->4=" + 2 + ")");
        System.out.println("Путь 0->2->1->3->4: " + (2 + 1 + 5 + 2) +
                " (0->2=" + 2 + ", 2->1=" + 1 + ", 1->3=" + 5 + ", 3->4=" + 2 + ")");
    }
}