public class MyMinHeap {
    private MyArrayList list = new MyArrayList();

    public void insert(Student item) {
        list.add(item);
        int i = list.size() - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (list.get(i).compareTo(list.get(parent)) >= 0) break;
            swap(i, parent);
            i = parent;
        }
    }

    public Student extractMin() {
        Student min = list.getFirst();
        Student last = list.removeLast();
        if (list.size() > 0) {
            list.set(last, 0);
            heapifyDown(0);
        }
        return min;
    }

    private void heapifyDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;
            if (left < list.size() && list.get(left).compareTo(list.get(smallest)) < 0) smallest = left;
            if (right < list.size() && list.get(right).compareTo(list.get(smallest)) < 0) smallest = right;
            if (smallest == i) return;
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int a, int b) {
        Student temp = list.get(a);
        list.set(list.get(b), a);
        list.set(temp, b);
    }

    public Student peek() { return list.getFirst(); }
    public boolean isEmpty() { return list.size() == 0; }
    public int size() { return list.size(); }
}