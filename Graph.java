public class Graph {
    private static final int MAX = 1000;
    private int[] vertices = new int[MAX];
    private int[] from = new int[MAX];
    private int[] to = new int[MAX];
    private int vertexCount = 0;
    private int edgeCount = 0;

    // Поиск вершины
    private int findVertex(int id) {
        for (int i = 0; i < vertexCount; i++) {
            if (vertices[i] == id) {
                return i;
            }
        }
        return -1;
    }

    // Добавление вершины
    public boolean addVertex(int id) {
        if (findVertex(id) != -1) {
            return false;
        }if (vertexCount == MAX) {
            return false;
        }
        vertices[vertexCount] = id;
        vertexCount++;
        return true;
    }

    // Добавление ребра
    public boolean addEdge(int a, int b) {
        if (a == b || edgeCount == MAX) {
            return false;
        }

        // Проверка повторения ребра
        for (int i = 0; i < edgeCount; i++) {
            if (from[i] == a && to[i] == b) {
                return false;
            }
        }
        int missing = 0;
        if (findVertex(a) == -1) {
            missing++;
        }
        if (findVertex(b) == -1) {
            missing++;
        }
        if (vertexCount + missing > MAX) {
            return false;
        }
        addVertex(a);
        addVertex(b);
        from[edgeCount] = a;
        to[edgeCount] = b;
        edgeCount++;
        return true;
    }

    // Вывод графа
    public void printGraph() {
        if (edgeCount == 0) {
            System.out.println("Граф не содержит ребер");
            return;
        }for (int i = 0; i < edgeCount; i++) {
            System.out.println(from[i] + " -> " + to[i]);
        }
    }

    // Получение и вывод вершин
    public void printVertices() {
        // Сортировка копии массива
        int[] copy = new int[vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            copy[i] = vertices[i];
        }
        for (int i = 0; i < vertexCount - 1; i++) {
            for (int j = 0; j < vertexCount - 1 - i; j++) {
                if (copy[j] > copy[j + 1]) {
                    int temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < vertexCount; i++) {
            System.out.print(copy[i] + " ");
        }
        System.out.println();
    }

    // Вершины, соединенные не менее чем с заданным
    // количеством ребер
    public void verticesWithAtLeastEdges(int count) {
        for (int i = 0; i < vertexCount; i++) {
            int degree = 0;
            for (int j = 0; j < edgeCount; j++) {
                if (from[j] == vertices[i] ||
                    to[j] == vertices[i]) {
                    degree++;
                }
            }
            if (degree >= count) {
                System.out.print(vertices[i] + " ");
            }
        }
        System.out.println();
    }

    // Вершины с преобладанием входящих ребер
    public void verticesWithMoreIncoming() {
        for (int i = 0; i < vertexCount; i++) {
            int incoming = 0;
            int outgoing = 0;
            for (int j = 0; j < edgeCount; j++) {
                if (to[j] == vertices[i]) {
                    incoming++;
                }
                if (from[j] == vertices[i]) {
                    outgoing++;
                }
            }
            if (incoming > outgoing) {
                System.out.print(vertices[i] + " ");
            }
        }
        System.out.println();
    }

    // Перенаправление ребра
    public boolean reverseEdge(int a, int b) {
        int index = -1;
        for (int i = 0; i < edgeCount; i++) {
            if (from[i] == a && to[i] == b) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return false;
        }

        // Проверка существования обратного ребра
        for (int i = 0; i < edgeCount; i++) {
            if (from[i] == b && to[i] == a) {
                return false;
            }
        }
        from[index] = b;
        to[index] = a;
        return true;
    }

    // Удаление ребра
    public boolean removeEdge(int a, int b) {
        for (int i = 0; i < edgeCount; i++) {
            if (from[i] == a && to[i] == b) {
                for (int j = i; j < edgeCount - 1; j++) {
                    from[j] = from[j + 1];
                    to[j] = to[j + 1];
                }
                edgeCount--;
                return true;
            }
        }
        return false;
    }

    // Удаление вершины
    public boolean removeVertex(int id) {
        int index = findVertex(id);
        if (index == -1) {
            return false;
        }

        // Удаление вершины из массива
        for (int i = index; i < vertexCount - 1; i++) {
            vertices[i] = vertices[i + 1];
        }vertexCount--;

        // Удаление всех связанных ребер
        for (int i = 0; i < edgeCount; ) {
            if (from[i] == id || to[i] == id) {
                for (int j = i; j < edgeCount - 1; j++) {
                    from[j] = from[j + 1];
                    to[j] = to[j + 1];
                }
                edgeCount--;
            } else {
                i++;
            }
        }return true;
    }

    // Удаление вершин с минимальной разницей
    public void removeVerticesWithMinDifference() {
        if (vertexCount == 0) {
            return;
        }
        int min = Integer.MAX_VALUE;
        int[] differences = new int[MAX];

        // Поиск минимальной разницы
        for (int i = 0; i < vertexCount; i++) {
            int incoming = 0;
            int outgoing = 0;
            for (int j = 0; j < edgeCount; j++) {
                if (to[j] == vertices[i]) {
                    incoming++;
                }
                if (from[j] == vertices[i]) {
                    outgoing++;
                }
            }
            int difference = Math.abs(incoming - outgoing);
            differences[i] = difference;
            if (difference < min) {
                min = difference;
            }
        }
        // Удаление всех подходящих вершин
        for (int i = vertexCount - 1; i >= 0; i--) {
            if (differences[i] == min) {
                removeVertex(vertices[i]);
            }
        }
    }

    // Поиск вершин, достижимых не более чем за n ходов
    public void reachableInSteps(int start, int n) {
        if (findVertex(start) == -1 || n <= 0) {
            System.out.println("Нет достижимых вершин");
            return;
        }
        int[] queue = new int[MAX];
        int[] distance = new int[MAX];
        int head = 0;
        int tail = 0;
        queue[tail] = start;
        distance[tail] = 0;
        tail++;
        while (head < tail) {
            int current = queue[head];
            int currentDistance = distance[head];
            head++;
            if (currentDistance == n) {
                continue;
            }
            for (int i = 0; i < edgeCount; i++) {
                if (from[i] == current) {
                    int next = to[i];
                    boolean found = false;

                    // Проверяем, посещали ли вершину
                    for (int j = 0; j < tail; j++) {
                        if (queue[j] == next) {
                            found = true;
                            break;
                        }
                    }if (!found && tail < MAX) {
                        queue[tail] = next;
                        distance[tail] = currentDistance + 1;
                        tail++;
                    }
                }
            }
        }

        // Вывод результата без начальной вершины
        for (int i = 1; i < tail; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    // Достижимые вершины за два хода
    public void reachableInTwoSteps(int start) {
        reachableInSteps(start, 2);
    }

    // Объединение двух графов
    public void merge(Graph other) {
        for (int i = 0; i < other.vertexCount; i++) {
            addVertex(other.vertices[i]);
        }
        for (int i = 0; i < other.edgeCount; i++) {
            addEdge(other.from[i], other.to[i]);
        }
    }

    // Удаление повторений из массива
    // Результат записывается в другой массив
    public static int uniqueArray(int[] array,int length,int[] result) {
        int count = 0;
        for (int i = 0; i < length; i++) {
            boolean found = false;
            for (int j = 0; j < count; j++) {
                if (result[j] == array[i]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                result[count] = array[i];
                count++;
            }
        }return count;
    }
}
