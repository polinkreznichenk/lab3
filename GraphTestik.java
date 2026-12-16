import java.util.Arrays;
public class GraphTest {
    public static void check(String name, boolean condition) {
        if (condition) {
            System.out.println(name + ": OK");
        } else {
            System.out.println(name + ": ERROR");
        }
    }public static void main(String[] args) {Graph graph = new Graph();

        // Добавление ребер
        check("Добавление ребра", graph.addEdge(1, 2));

        // Проверка повторения
        check("Запрет повторного ребра", !graph.addEdge(1, 2));

        // Проверка петли
        check("Запрет ребра в себя",!graph.addEdge(3, 3));
        
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 2);
        graph.addEdge(4, 5);
        System.out.println("\nПроверка количества вершин:");
        graph.printVertices();
        System.out.println("Вершины с количеством ребер не менее 3:");
        graph.verticesWithAtLeastEdges(3);
        System.out.println("Вершины с преобладанием входящих ребер:");
        graph.verticesWithMoreIncoming();
        System.out.println("Достижимые из вершины 1 за 2 хода:");
        graph.reachableInTwoSteps(1);
        System.out.println("Достижимые из вершины 1 за 3 хода:");
        graph.reachableInSteps(1, 3);

        // Перенаправление
        check("Перенаправление ребра",graph.reverseEdge(1, 2));
        check("Запрет создания обратного повторения", !graph.reverseEdge(2, 1));

        // Удаление ребра
        check("Удаление ребра",graph.removeEdge(1, 3));
        check("Повторное удаление ребра",!graph.removeEdge(1, 3));

        // Удаление вершины
        check("Удаление вершины",graph.removeVertex(5));
        check("Повторное удаление вершины",!graph.removeVertex(5));

        // Удаление вершин с минимальной разницей
        Graph graph2 = new Graph();
        graph2.addEdge(1, 2);
        graph2.addEdge(2, 3);
        graph2.addEdge(4, 5);
        graph2.removeVerticesWithMinDifference();
        System.out.println("\nВершины после удаления:");
        graph2.printVertices();

        // Объединение графов
        Graph first = new Graph();
        Graph second = new Graph();
        first.addEdge(1, 2);
        second.addEdge(2, 3);
        first.merge(second);
        System.out.println("\nГраф после объединения:");
        first.printGraph();

        // Удаление повторений
        int[] array = {1, 2, 2, 3, 1, 4};
        int[] result = new int[1000];
        int count = Graph.uniqueArray(array,array.length,result);
        int[] expected = {1, 2, 3, 4};
        boolean correct = count == expected.length;
        for (int i = 0; i < count && correct; i++) {
            if (result[i] != expected[i]) {
                correct = false;
            }
        }
        check("Удаление повторений из массива", correct);
        System.out.println("\nТестирование завершено.");
    }
}
