import java.util.Arrays;
public class GraphTest {
    public static void check(String name, boolean condition) {
        if (condition) {
            System.out.println(name + ": OK");
        } else {
            System.out.println(name + ": ERROR");
        }
    }
    public static void main(String[] args) {
        Graph graph = new Graph();

        // 1. Добавление ребер
        check("Добавление ребра", graph.addEdge(1, 2));

        // 2. Проверка повторения
        check("Запрет повторного ребра", !graph.addEdge(1, 2));

        // 3. Проверка петли
        check("Запрет ребра в себя", !graph.addEdge(3, 3));
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 2);
        graph.addEdge(4, 5);

        // 4. Получение вершин
        check("Получение вершин",graph.getVertices().equals(Arrays.asList(1, 2, 3, 4, 5)));

        // 5. Поиск вершин с заданным количеством ребер
        check("Поиск вершин по количеству ребер", graph.getVerticesWithAtLeastEdges(3).equals(Arrays.asList(2, 3, 4)));

        // 6. Входящие ребра больше исходящих
        check("Поиск входящих ребер", graph.getVerticesWithMoreIncoming().equals(Arrays.asList(2, 3, 5)));

        // 7. Достижимость за два хода
        check("Достижимость за два хода", graph.reachableInTwoSteps(1).equals(Arrays.asList(2, 3, 4)));

        // 8. Достижимость за три хода
        check("Достижимость за три хода", graph.reachableInSteps(1, 3).equals(Arrays.asList(2, 3, 4, 5)));

        // 9. Перенаправление ребра
        check("Перенаправление ребра", graph.reverseEdge(1, 2));
        check("Проверка нового направления", graph.getEdges().get(0)[0] == 2 && graph.getEdges().get(0)[1] == 1);

        // 10. Удаление ребра
        check("Удаление ребра", graph.removeEdge(1, 3));
        check("Проверка удаления ребра", !graph.removeEdge(1, 3));

        // 11. Удаление вершины
        check("Удаление вершины", graph.removeVertex(5));
        check("Проверка удаления вершины", !graph.getVertices().contains(5));

        // 12. Удаление вершин с минимальной разницей
        Graph graph2 = new Graph();
        graph2.addEdge(1, 2);
        graph2.addEdge(2, 3);
        graph2.addEdge(4, 5);
        graph2.removeVerticesWithMinDifference();
        check("Удаление вершин с минимальной разницей",!graph2.getVertices().contains(2));

        // 13. Объединение графов
        Graph first = new Graph();
        Graph second = new Graph();
        first.addEdge(1, 2);
        second.addEdge(2, 3);
        first.merge(second);
        check("Объединение графов",first.getEdges().size() == 2);

        // 14. Удаление повторений из массива
        int[] array = {1, 2, 2, 3, 1, 4};
        int[] result = Graph.uniqueArray(array);
        check("Удаление повторений",Arrays.equals(result, new int[]{1, 2, 3, 4}));
        System.out.println("\nТестирование завершено.");
    }
}
