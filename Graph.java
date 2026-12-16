import java.util.ArrayList;
import java.util.Collections;

public class Graph {

    private ArrayList<Integer> vertices;
    private ArrayList<Edge> edges;

    // Класс для хранения одного ребра
    private static class Edge {
        int from;
        int to;
        Edge(int from, int to) {
            this.from = from;
            this.to = to;
        }
    }

    // Создание пустого графа
    public Graph() {
        vertices = new ArrayList<>();
        edges = new ArrayList<>();
    }

    // Добавление вершины
    public void addVertex(int id) {
        if (!vertices.contains(id)) {
            vertices.add(id);
        }
    }

    // Добавление ребра
    public boolean addEdge(int from, int to) {
        if (from == to) {
            return false;
        }
        for (Edge edge : edges) {
            if (edge.from == from && edge.to == to) {
                return false;
            }
        }
        addVertex(from);
        addVertex(to);
        edges.add(new Edge(from, to));
        return true;
    }

    // Вывод всех ребер
    public void printGraph() {
        if (edges.isEmpty()) {
            System.out.println("Граф не содержит ребер");
            return;
        }
        for (Edge edge : edges) {
            System.out.println(edge.from + " -> " + edge.to);
        }
    }

    // Получение всех вершин по возрастанию
    public ArrayList<Integer> getVertices() {
        ArrayList<Integer> result = new ArrayList<>(vertices);
        Collections.sort(result);
        return result;
    }

    // Получение всех ребер
    public ArrayList<int[]> getEdges() {
        ArrayList<int[]> result = new ArrayList<>();
        for (Edge edge : edges) {
            result.add(new int[]{edge.from, edge.to});
        }
        return result;
    }

    // Вывод вершин
    public void printVertices() {
        System.out.println(getVertices());
    }

    // Вершины, у которых не менее заданного количества ребер
    public ArrayList<Integer> getVerticesWithAtLeastEdges(int count) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int vertex : vertices) {
            int degree = 0;
            for (Edge edge : edges) {
                if (edge.from == vertex || edge.to == vertex) {
                    degree++;
                }
            } 
            if (degree >= count) {
                result.add(vertex);
            }
        }
        Collections.sort(result);
        return result;
    }

    // Вершины, в которые входит больше ребер, чем выходит
    public ArrayList<Integer> getVerticesWithMoreIncoming() {
        ArrayList<Integer> result = new ArrayList<>();
        for (int vertex : vertices) {
            int incoming = 0;
            int outgoing = 0;
            for (Edge edge : edges) {
                if (edge.to == vertex) {
                    incoming++;
                }
                if (edge.from == vertex) {
                    outgoing++;
                }
            }
            if (incoming > outgoing) {
                result.add(vertex);
            }
        }
        Collections.sort(result);
        return result;
    }

    // Перенаправление ребра
    public boolean reverseEdge(int from, int to) {
        for (int i = 0; i < edges.size(); i++) {
            Edge edge = edges.get(i);
            if (edge.from == from && edge.to == to) {

                // Проверяем, нет ли уже обратного ребра
                for (Edge other : edges) {
                    if (other.from == to && other.to == from) {
                        return false;
                    }
                }
                edge.from = to;
                edge.to = from;
                return true;
            }
        }return false;
    }

    // Удаление ребра
    public boolean removeEdge(int from, int to) {
        for (int i = 0; i < edges.size(); i++) {
            Edge edge = edges.get(i);
            if (edge.from == from && edge.to == to) {
                edges.remove(i);
                return true;
            }
        }return false;
    }

    // Удаление вершины и всех связанных с ней ребер
    public boolean removeVertex(int id) {
        if (!vertices.contains(id)) {
            return false;
        }
        vertices.remove(Integer.valueOf(id));
        for (int i = edges.size() - 1; i >= 0; i--) {
            Edge edge = edges.get(i); 
            if (edge.from == id || edge.to == id) {
                edges.remove(i);
            }
        }return true;
    }

    // Удаление вершин с минимальной разницей
    public void removeVerticesWithMinDifference() {
        if (vertices.isEmpty()) {
            return;
        }
        int minDifference = Integer.MAX_VALUE;
        ArrayList<Integer> differences = new ArrayList<>();
        for (int vertex : vertices) {
            int incoming = 0;
            int outgoing = 0;
            for (Edge edge : edges) {
                if (edge.to == vertex) {
                    incoming++;
                }
                if (edge.from == vertex) {
                    outgoing++;
                }
            }
            int difference = Math.abs(incoming - outgoing);
            differences.add(difference);
            if (difference < minDifference) {
                minDifference = difference;
            }
        }
        ArrayList<Integer> toRemove = new ArrayList<>();
        for (int i = 0; i < vertices.size(); i++) {
            if (differences.get(i) == minDifference) {
                toRemove.add(vertices.get(i));
            }
        }for (int vertex : toRemove) {
            removeVertex(vertex);
        }
    }

    // Поиск вершин, достижимых не более чем за n ходов
    public ArrayList<Integer> reachableInSteps(int start, int n) {
        ArrayList<Integer> result = new ArrayList<>();
        if (!vertices.contains(start) || n <= 0) {
            return result;
        }
        ArrayList<Integer> queue = new ArrayList<>();
        ArrayList<Integer> distances = new ArrayList<>();
        queue.add(start);
        distances.add(0);
        int index = 0;
        while (index < queue.size()) {
            int current = queue.get(index);
            int distance = distances.get(index);
            index++;
            if (distance == n) {
                continue;
            }for (Edge edge : edges) {
                if (edge.from == current) {
                    int next = edge.to;
                    if (!queue.contains(next)) {
                        queue.add(next);
                        distances.add(distance + 1);
                    }
                }
            }
        }
        for (int vertex : queue) {
            if (vertex != start) {
                result.add(vertex);
            }
        }
        Collections.sort(result);
        return result;
    }

    // Достижимые вершины не более чем за два хода
    public ArrayList<Integer> reachableInTwoSteps(int start) {
        return reachableInSteps(start, 2);
    }

    // Объединение двух графов
    public void merge(Graph other) {
        for (int vertex : other.vertices) {
            addVertex(vertex);
        }for (Edge edge : other.edges) {
            addEdge(edge.from, edge.to);
        }
    }

    // Удаление повторяющихся элементов массива
    public static int[] uniqueArray(int[] array) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int number : array) {
            if (!result.contains(number)) {
                result.add(number);
            }
        }
        int[] answer = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            answer[i] = result.get(i);
        }return answer;
    }
}
