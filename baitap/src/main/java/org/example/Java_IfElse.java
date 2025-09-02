package org.example;

import java.util.Scanner;

public class Java_IfElse {

    public  static void main(String[] args)
    {
        int firstNumber, secondNumber;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Mời nhập vào số thứ nhất: ");
        firstNumber = scanner.nextInt();
        System.out.println("Mời nhập vào số thứ hai: ");
        secondNumber =scanner.nextInt();

        // gán giá trị của biến firstNumber cho minNumber
        int minNumber = firstNumber;

        if(firstNumber > secondNumber)
            minNumber = secondNumber;

        System.out.println("Số nhỏ nhất trong 2 số " + firstNumber + " và " + secondNumber + " là: " + minNumber);

        // số chẵn là số chia hết cho 2
        if (firstNumber % 2 == 0)
        {
            System.out.println("Số thứ nhất " + firstNumber + " là số chẵn");
        }
        else
        {
            System.out.println("Số thứ nhất " + firstNumber + " là số lẻ");
        }

        if (secondNumber % 2 == 0)
        {
            System.out.println("Số thứ hai " + secondNumber + " là số chẵn");
        }
        else
        {
            System.out.println("Số thứ hai " + secondNumber + " là số lẻ");
        }
    }

}
