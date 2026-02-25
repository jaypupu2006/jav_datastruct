package app;

import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Arrays;

public class Lab34_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // ตรวจสอบว่ามีข้อมูล input หรือไม่
        if (!sc.hasNextInt()) {
            sc.close(); // ปิด Scanner ก่อน return เพื่อแก้ Warning
            return;
        }

        int n = sc.nextInt();
        int[] cards = new int[n];
        for (int i = 0; i < n; i++) {
            if (sc.hasNextInt()) {
                cards[i] = sc.nextInt();
            }
        }

        // 1. เรียงไพ่จากน้อยไปมาก เพื่อหาลำดับการเปิดที่ถูกต้อง
        Arrays.sort(cards);

        // 2. ใช้ Deque จำลองกระบวนการย้อนกลับ
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            if (!deque.isEmpty()) {
                // กติกาปกติ: เอาใบที่ 2 ไปซ่อนท้าย
                // ย้อนกลับ: เอาใบสุดท้าย กลับมาไว้ข้างหน้า
                int last = deque.removeLast();
                deque.addFirst(last);
            }
            // ใส่ไพ่ใบที่เล็กที่สุด ณ รอบนั้นลงไปข้างหน้าสุด
            deque.addFirst(cards[i]);
        }

        // 3. แสดงผลลัพธ์การจัดเรียงไพ่ในตอนเริ่มต้น
        while (!deque.isEmpty()) {
            System.out.print(deque.removeFirst() + (deque.isEmpty() ? "" : " "));
        }
        System.out.println();
        
        // ปิด Scanner เพื่อป้องกัน Resource Leak
        sc.close();
    }
}