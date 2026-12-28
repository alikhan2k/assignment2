import java.util.Iterator;

public class MyLinkedList implements MyList {
    // один узел цепочки
    private class MyNode {
        Student element;
        MyNode next;
        MyNode prev;

        MyNode(Student element) { this.element = element; }
    }

    private MyNode head;
    private MyNode tail;
    private int size = 0;

    // дойти до узла с номером index
    private MyNode node(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Bad index: " + index);
        }
        MyNode current = head;
        for (int i = 0; i < index; i++) current = current.next;
        return current;
    }

    public void add(Student item) { addLast(item); }

    public void addFirst(Student item) {
        MyNode n = new MyNode(item);
        if (size == 0) {
            head = tail = n;
        } else {
            n.next = head;
            head.prev = n;
            head = n;
        }
        size++;
    }

    public void addLast(Student item) {
        MyNode n = new MyNode(item);
        if (size == 0) {
            head = tail = n;
        } else {
            n.prev = tail;
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public void add(Student item, int index) {
        if (index == 0) {
            addFirst(item);
        } else if (index == size) {
            addLast(item);
        } else {
            MyNode after = node(index);
            MyNode n = new MyNode(item);
            // вставляем n между after.prev и after
            n.prev = after.prev;
            n.next = after;
            after.prev.next = n;
            after.prev = n;
            size++;
        }
    }

    public void set(Student item, int index) { node(index).element = item; }
    public Student get(int index) { return node(index).element; }
    public Student getFirst() { return get(0); }
    public Student getLast() {
        if (size == 0) throw new IndexOutOfBoundsException("List is empty");
        return tail.element;
    }

    private Student unlink(MyNode n) {
        if (n.prev == null) head = n.next;
        else n.prev.next = n.next;
        if (n.next == null) tail = n.prev;
        else n.next.prev = n.prev;
        size--;
        return n.element;
    }

    public Student remove(int index) { return unlink(node(index)); }
    public Student removeFirst() { return unlink(node(0)); }
    public Student removeLast() {
        if (size == 0) throw new IndexOutOfBoundsException("List is empty");
        return unlink(tail);
    }

    public void sort() {
        for (int i = 0; i < size - 1; i++) {
            for (MyNode c = head; c.next != null; c = c.next) {
                if (c.element.compareTo(c.next.element) > 0) {
                    Student temp = c.element;
                    c.element = c.next.element;
                    c.next.element = temp;
                }
            }
        }
    }

    public int indexOf(Student item) {
        int i = 0;
        for (MyNode c = head; c != null; c = c.next, i++) {
            if (c.element.equals(item)) return i;
        }
        return -1;
    }

    public int lastIndexOf(Student item) {
        int i = size - 1;
        for (MyNode c = tail; c != null; c = c.prev, i--) {
            if (c.element.equals(item)) return i;
        }
        return -1;
    }

    public boolean exists(Student item) { return indexOf(item) != -1; }

    public Student[] toArray() {
        Student[] result = new Student[size];
        int i = 0;
        for (MyNode c = head; c != null; c = c.next) result[i++] = c.element;
        return result;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    public int size() { return size; }

    public Iterator<Student> iterator() {
        return new Iterator<Student>() {
            private MyNode current = head;
            public boolean hasNext() { return current != null; }
            public Student next() {
                Student item = current.element;
                current = current.next;
                return item;
            }
        };
    }
}