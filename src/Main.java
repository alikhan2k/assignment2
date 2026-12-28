public class Main {
    static Student a = new Student("Ali", 3);
    static Student b = new Student("Dana", 4);
    static Student c = new Student("Timur", 1);
    static Student d = new Student("Aida", 2);

    public static void main(String[] args) {
        System.out.println("=== MyArrayList ===");
        testList(new MyArrayList());
        System.out.println("=== MyLinkedList ===");
        testList(new MyLinkedList());

        System.out.println("=== MyStack ===");
        MyStack stack = new MyStack();
        stack.push(a);
        stack.push(b);
        stack.push(c);
        System.out.println("size: " + stack.size() + ", peek: " + stack.peek());
        while (!stack.isEmpty()) System.out.println("pop: " + stack.pop());

        System.out.println("=== MyQueue ===");
        MyQueue queue = new MyQueue();
        queue.enqueue(a);
        queue.enqueue(b);
        queue.enqueue(c);
        System.out.println("size: " + queue.size() + ", peek: " + queue.peek());
        while (!queue.isEmpty()) System.out.println("dequeue: " + queue.dequeue());

        System.out.println("=== MyMinHeap ===");
        MyMinHeap heap = new MyMinHeap();
        heap.insert(a);
        heap.insert(b);
        heap.insert(c);
        heap.insert(d);
        System.out.println("size: " + heap.size() + ", peek: " + heap.peek());
        while (!heap.isEmpty()) System.out.println("extractMin: " + heap.extractMin());
    }

    static void testList(MyList list) {
        list.add(a);
        list.addFirst(b);
        list.addLast(c);
        list.add(d, 1);
        list.add(a);
        print("add", list);
        list.set(c, 0);
        print("set", list);
        System.out.println("get(1): " + list.get(1));
        System.out.println("first: " + list.getFirst() + ", last: " + list.getLast());
        System.out.println("indexOf Ali: " + list.indexOf(a));
        System.out.println("lastIndexOf Ali: " + list.lastIndexOf(a));
        System.out.println("exists Dana: " + list.exists(b));
        System.out.println("remove(1): " + list.remove(1));
        System.out.println("removeFirst: " + list.removeFirst());
        System.out.println("removeLast: " + list.removeLast());
        print("after remove", list);
        list.add(b);
        list.add(d);
        list.sort();
        print("sort", list);
        System.out.println("toArray length: " + list.toArray().length);
        list.clear();
        System.out.println("size after clear: " + list.size());
    }

    static void print(String title, MyList list) {
        System.out.print(title + ": ");
        for (Student s : list) System.out.print(s + "  ");
        System.out.println();
    }
}