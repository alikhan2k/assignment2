public class MyQueue {
    private MyLinkedList list = new MyLinkedList();

    public void enqueue(Student item) { list.addLast(item); }
    public Student dequeue() { return list.removeFirst(); }
    public Student peek() { return list.getFirst(); }
    public boolean isEmpty() { return list.size() == 0; }
    public int size() { return list.size(); }
}