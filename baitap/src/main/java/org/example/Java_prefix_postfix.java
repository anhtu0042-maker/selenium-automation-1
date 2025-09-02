package org.example;

public class Java_prefix_postfix {
    public static void  main(String[] args)
    {
        int firstnumber = 3, secondNumber = 20;
        int result = firstnumber++ + ++secondNumber - 8;
        System.out.println("First variable = " + firstnumber);
        System.out.println("Second variable = " + secondNumber);
        System.out.println("Third variable = " + result);

        // Sử dụng toán tử luận lý điều kiện
        System.out.println("Kết quả của (firstNumber < 10) && (secondNumber < 10) là " +
                ((firstnumber < 10) && (secondNumber < 10)));    // Toán tử AND
        System.out.println("Kết quả của (firstNumber < 10) || (secondNumber < 10) là " +
                ((firstnumber < 10) || (secondNumber < 10)));    // Toán tử OR

        int x = 10;
        System.out.println(++x); // In ra 11 (tăng trước, rồi in)
        System.out.println(x++); // In ra 11 (in trước, rồi tăng)
        System.out.println(x);   // In ra 12 (sau khi tăng)
    }
}
