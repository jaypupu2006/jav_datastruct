package app;

import datastruct.Stack;
import java.util.Scanner;

public class Lab34_1 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    if (!sc.hasNextLine()) {
        sc.close(); // ปิดตรงนี้ด้วยถ้าไม่มีข้อมูล
        return;
    }
    
    String input = sc.nextLine();
    if (isBalanced(input)) {
        System.out.println("The string is balanced");
    } else {
        System.out.println("The string is not balanced");
    }
    
    sc.close(); // เพิ่มบรรทัดนี้เพื่อปิดการใช้งาน Scanner
}

    public static boolean isBalanced(String s) {
        Stack stack = new Stack();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // ถ้าเป็นวงเล็บเปิด ให้ Push ลง Stack
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c); // หมายเหตุ: Stack ของเรารับ int แต่ char แปลงเป็น int ได้ครับ
            } 
            // ถ้าเป็นวงเล็บปิด
            else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false; // ปิดก่อนเปิด = ไม่สมดุล

                char top = (char) stack.pop();
                if (!isMatching(top, c)) return false; // คู่ไม่ตรงกัน = ไม่สมดุล
            }
        }
        // สุดท้ายถ้า Stack ว่าง แสดงว่าจับคู่ครบพอดี
        return stack.isEmpty();
    }

    private static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}