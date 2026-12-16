public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        // Добавляем ребра
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);
        System.out.println("Исходный граф:");
        graph.printGraph();
        System.out.println("\nВсе вершины:");
        graph.printVertices();
        System.out.println("\nВершины с не менее чем 2 ребрами:");
        System.out.println(graph.getVerticesWithAtLeastEdges(2));
        System.out.println("\nВершины с преобладанием входящих ребер:");
        System.out.println(graph.getVerticesWithMoreIncoming());
        System.out.println("\nДостижимые из вершины 1 за 2 хода:");
        System.out.println(graph.reachableInTwoSteps(1));
        System.out.println("\nДостижимые из вершины 1 за 3 хода:");
        System.out.println(graph.reachableInSteps(1, 3));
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

        // Второй граф
        Graph graph2 = new Graph();
        graph2.addEdge(10, 11);
        graph2.addEdge(11, 12);
        System.out.println("\nВторой граф:");
        graph2.printGraph();
        System.out.println("\nОбъединение графов:");
        graph.merge(graph2);
        graph.printGraph();

        // Удаление повторений
        int[] numbers = {1, 2, 2, 3, 1, 4, 4};
        System.out.println("\nМассив без повторений:");
        int[] unique = Graph.uniqueArray(numbers);
        for (int number : unique) {
            System.out.print(number + " ");
        }
    }
}
