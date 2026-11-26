package Labs.lab4_2;

public class PriorityQueueImpl implements PriorityQueue<Integer> {
    private static final int LIMIT = 100_000;

    private final Entry[] heap = new Entry[LIMIT + 1];
    private final int[] position = new int[LIMIT + 1];

    private int size;
    private long insertionCount;

    @Override
    public void enqueue(Integer value) {
        size++;
        insertionCount++;

        heap[size] = new Entry(value, insertionCount);
        position[(int) insertionCount] = size;

        siftUp(size);
    }

    public long maxInsertionNumber() {
        if (size == 0) {
            return 0;
        }
        return heap[1].insertionNumber;
    }

    @Override
    public Integer dequeueMax() {
        if (size == 0) {
            return null;
        }

        Entry removed = heap[1];
        swap(1, size);
        heap[size] = null;
        size--;

        position[(int) removed.insertionNumber] = 0;
        siftDown(1);

        return removed.value;
    }

    @Override
    public void increment(long operation, Integer addition) {
        if (operation < 1 || operation > insertionCount) {
            return;
        }

        int p = position[(int) operation];
        if (p == 0) {
            return;
        }

        heap[p].value = Math.addExact(heap[p].value, addition);

        if (addition > 0) {
            siftUp(p);
        } else if (addition < 0) {
            siftDown(p);
        }
    }

    private void siftUp(int p) {
        while (p > 1) {
            int parent = p / 2;

            if (heap[p].value <= heap[parent].value) {
                break;
            }

            swap(p, parent);
            p = parent;
        }
    }

    private void siftDown(int p) {
        while (2 * p <= size) {
            int child = 2 * p;
            int right = child + 1;

            if (right <= size && heap[right].value > heap[child].value) {
                child = right;
            }

            if (heap[p].value >= heap[child].value) {
                break;
            }

            swap(p, child);
            p = child;
        }
    }

    private void swap(int a, int b) {
        Entry temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;

        position[(int) heap[a].insertionNumber] = a;
        position[(int) heap[b].insertionNumber] = b;
    }
}
