package datastruct;

public class Stack {
    private LinkedList list = new LinkedList();

    // เพิ่มข้อมูล (Push) เข้าที่ต้นลิสต์
    public void push(int data) {
        list.addFirst(data);
    }

    // ดึงข้อมูลออก (Pop) จากต้นลิสต์
    public int pop() {
        return list.removeFirst();
    }

    // ดูค่าบนสุด (Peek)
    public int peek() {
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}