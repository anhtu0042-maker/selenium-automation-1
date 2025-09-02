package org.example;

import java.util.Scanner;

public class Java_Switch1 {
    public static void main(String[] args)
    {
        int nhapLop;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào số lớp: ");
        nhapLop = scanner.nextInt();

        switch (nhapLop)
        {
            case 0:
                System.out.println("Bạn học lớp mẫu giáo");
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Bạn học cấp 1");
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                System.out.println("bạn học cấp 2");
                break;
            case 10:
            case 11:
            case 12:
                System.out.println("Bạn học cấp 3");
            default:
                System.out.println("Bạn đã hoàn tất chương trình học ngoài lớp 12");
        }
    }
}
