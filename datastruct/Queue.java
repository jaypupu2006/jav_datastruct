package datastruct;

public class Queue {
    private LinkedList list = new LinkedList();

    // เข้าแถว (Enqueue) ที่ท้ายลิสต์
    public void enqueue(int data) {
        list.addLast(data);
    }

    // ออกจากแถว (Dequeue) ที่ต้นลิสต์
    public int dequeue() {
        return list.removeFirst();
    }

    // ดูค่าแรกในแถว (Peek)
    public int peek() {
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}