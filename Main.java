public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        // Добавление ребер
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);
        System.out.println("Исходный граф:");
        graph.printGraph();
        System.out.println("\nВсе вершины:");
        graph.printVertices();
        System.out.println("\nВершины с количеством ребер не менее 2:");
        graph.verticesWithAtLeastEdges(2);
        System.out.println("\nВершины с преобладанием входящих ребер:");
        graph.verticesWithMoreIncoming();
        System.out.println("\nДостижимые из вершины 1 за 2 хода:");
        graph.reachableInTwoSteps(1);
        System.out.println("\nДостижимые из вершины 1 за 3 хода:");
        graph.reachableInSteps(1, 3);
        System.out.println("\nПеренаправление ребра 1 -> 2:");
        graph.reverseEdge(1, 2);
        graph.printGraph();
        System.out.println("\nУдаление ребра 3 -> 4:");
        graph.removeEdge(3, 4);
        graph.printGraph();
        System.out.println("\nУдаление вершины 5:");
        graph.removeVertex(5);
        graph.printGraph();
        System.out.println("\nУдаление вершин с минимальной разницей:");
        graph.removeVerticesWithMinDifference();
        graph.printGraph();

        // Создание второго графа
        Graph graph2 = new Graph();
        graph2.addEdge(10, 11);
        graph2.addEdge(11, 12);
        System.out.println("\nВторой граф:");
        graph2.printGraph();

        // Объединение графов
        System.out.println("\nОбъединение графов:");
        graph.merge(graph2);
        graph.printGraph();

        // Удаление повторений из массива
        int[] numbers = {1, 2, 2, 3, 1, 4, 4};
        int[] result = new int[1000];
        int count = Graph.uniqueArray(numbers,numbers.length,result);
        System.out.println("\nМассив без повторений:");
        for (int i = 0; i < count; i++) {
            System.out.print(result[i] + " ");
        }System.out.println();
    }
}
