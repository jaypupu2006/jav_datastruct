package datastruct;

public class LinkedList {
    private Node head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.setNext(head);
        head = newNode;
        size++;
    }

    public void addLast(int data) {
        if (isEmpty()) {
            addFirst(data);
        } else {
            Node temp = head;
            while (temp.getNext() != null) {
                temp = temp.getNext();
            }
            temp.setNext(new Node(data));
            size++;
        }
    }

    public int removeFirst() {
        if (isEmpty()) return -1;
        int data = head.getData();
        head = head.getNext();
        size--;
        return data;
    }
    
    // ไว้สำหรับดูค่าที่หัวลิสต์โดยไม่ลบออก
    public int getFirst() {
        if (isEmpty()) return -1;
        return head.getData();
    }
    
    // เพิ่มตัวนี้ลงในคลาส LinkedList นะครับ
    public Node getHead() {
        return head;
    }
}