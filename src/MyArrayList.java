import java.util.Iterator;

public class MyArrayList implements MyList {
    private Student[] data = new Student[5];
    private int length = 0;

    private void check(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Bad index: " + index);
        }
    }


    private void grow() {
        if (length == data.length) {
            Student[] bigger = new Student[data.length * 2];
            for (int i = 0; i < length; i++) bigger[i] = data[i];
            data = bigger;
        }
    }

    public void add(Student item) {
        grow();
        data[length] = item;
        length++;
    }

    public void set(Student item, int index) {
        check(index);
        data[index] = item;
    }

    public void add(Student item, int index) {
        if (index != length) check(index);
        grow();
        for (int i = length; i > index; i--) data[i] = data[i - 1];
        data[index] = item;
        length++;
    }

    public void addFirst(Student item) { add(item, 0); }
    public void addLast(Student item) { add(item); }

    public Student get(int index) {
        check(index);
        return data[index];
    }

    public Student getFirst() { return get(0); }
    public Student getLast() { return get(length - 1); }

    public Student remove(int index) {
        check(index);
        Student removed = data[index];
        for (int i = index; i < length - 1; i++) data[i] = data[i + 1];
        length--;
        data[length] = null;
        return removed;
    }

    public Student removeFirst() { return remove(0); }
    public Student removeLast() { return remove(length - 1); }

    public void sort() {
        for (int i = 1; i < length; i++) {
            Student current = data[i];
            int j = i - 1;
            while (j >= 0 && data[j].compareTo(current) > 0) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = current;
        }
    }

    public int indexOf(Student item) {
        for (int i = 0; i < length; i++) {
            if (data[i].equals(item)) return i;
        }
        return -1;
    }

    public int lastIndexOf(Student item) {
        for (int i = length - 1; i >= 0; i--) {
            if (data[i].equals(item)) return i;
        }
        return -1;
    }

    public boolean exists(Student item) { return indexOf(item) != -1; }

    public Student[] toArray() {
        Student[] copy = new Student[length];
        for (int i = 0; i < length; i++) copy[i] = data[i];
        return copy;
    }

    public void clear() {
        data = new Student[5];
        length = 0;
    }

    public int size() { return length; }

    public Iterator<Student> iterator() {
        return new Iterator<Student>() {
            private int i = 0;
            public boolean hasNext() { return i < length; }
            public Student next() { return get(i++); }
        };
    }
}