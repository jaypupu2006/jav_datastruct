package app;

import datastruct.Node;
import datastruct.LinkedList;
import java.util.Scanner;

public class Lab2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();

        while (true) {
            if (!sc.hasNext()) break;
            String cmd = sc.next();
            if (cmd.equals("END")) break;

            switch (cmd) {
                case "INSH": // Insert Head
                    list.addFirst(sc.nextInt());
                    break;
                case "INSE": // Insert End
                    list.addLast(sc.nextInt());
                    break;
                case "INSA": // Insert After
                    insertAfter(list, sc.nextInt(), sc.nextInt());
                    break;
                case "DELH": // Delete Head
                    if (list.isEmpty()) System.out.println("Underflow");
                    else list.removeFirst();
                    break;
                case "DELE": // Delete End
                    deleteEnd(list);
                    break;
                case "DELX": // Delete X
                    deleteX(list, sc.nextInt());
                    break;
                case "TRAV": // Traversal
                    traverse(list);
                    break;
                case "SERC": // Search
                    search(list, sc.nextInt());
                    break;
            }
        }
        sc.close();
    }

    // --- Helper Methods ตามโจทย์กำหนด ---

    private static void traverse(LinkedList list) {
        if (list.isEmpty()) {
            System.out.println("Empty");
            return;
        }
        Node temp = list.getHead();
        while (temp != null) {
            System.out.print(temp.getData() + (temp.getNext() != null ? " " : ""));
            temp = temp.getNext();
        }
        System.out.println();
    }

    private static void search(LinkedList list, int x) {
        Node temp = list.getHead();
        int index = 0;
        while (temp != null) {
            if (temp.getData() == x) {
                System.out.println(index);
                return;
            }
            temp = temp.getNext();
            index++;
        }
        System.out.println("Not Found");
    }

    private static void insertAfter(LinkedList list, int x, int y) {
        Node temp = list.getHead();
        while (temp != null) {
            if (temp.getData() == y) {
                Node newNode = new Node(x);
                newNode.setNext(temp.getNext());
                temp.setNext(newNode);
                // อย่าลืมอัปเดต size ใน LinkedList ถ้าจำเป็น
                return;
            }
            temp = temp.getNext();
        }
    }

    private static void deleteEnd(LinkedList list) {
        if (list.isEmpty()) {
            System.out.println("Underflow");
            return;
        }
        if (list.getHead().getNext() == null) {
            list.removeFirst();
            return;
        }
        Node prev = null;
        Node curr = list.getHead();
        while (curr.getNext() != null) {
            prev = curr;
            curr = curr.getNext();
        }
        prev.setNext(null);
    }

    private static void deleteX(LinkedList list, int x) {
        if (list.isEmpty()) return;
        
        // กรณีตัวแรกเป็น x
        while (!list.isEmpty() && list.getHead().getData() == x) {
            list.removeFirst();
        }

        Node curr = list.getHead();
        while (curr != null && curr.getNext() != null) {
            if (curr.getNext().getData() == x) {
                curr.setNext(curr.getNext().getNext());
            } else {
                curr = curr.getNext();
            }
        }
    }
}