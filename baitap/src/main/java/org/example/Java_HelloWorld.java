package org.example;

import java.util.Scanner;

public class Java_HelloWorld {
    public static void main(String[] args)

    {
        String ten;
        Scanner scaner = new Scanner(System.in); // dùng để nhập và xuất dữ liệu trong Java (dữ liệu này có thể là số, ký tự hoặc chuỗi,...).
        // System.in là chuẩn đầu vào trong Java
        //Kí tự	Mô tả
        //\t	Chèn vào một khoảng trắng trong đoạn văn bản.
        //\b	Xóa lùi 1 ký tự trước \b trong đoạn văn bản. Có bao nhiêu ký tự \b thì sẽ xóa bấy nhiêu ký tự (chỉ hoạt động khi có chuỗi tồn tại phía trước và phía sau \b).
        //\n	Chèn một dòng mới trong đoạn văn bản.
        //\r	Thay thế các ký tự trước \r bằng số các ký tự phía sau \r
        //\'	Chèn vào dấu nháy đơn trong đoạn văn bản.
        //\"	Chèn vào dấu nháy kép trong đoạn văn bản.
        //\\	Chèn vào dấu \ trong đoạn văn bản.

        System.out.println("Mời bạn nhập chuỗi: "); // hiển thị dòng thông báo và xuống dòng
        ten = scaner.nextLine();//trả về kết quả nội dung của chuỗi mà chúng ta nhập vào và sau đó sẽ gán kết quả đó vào biến ten
        // hiển thị chuỗi
        System.out.println("Chào mừng bạn: " + ten + " dến với Hello Java World");

        //Vẽ hình tam giác
        System.out.println("     *     ");
        System.out.println("    ***    ");
        System.out.println("   *****   ");
        System.out.println("  *******  ");
        System.out.println(" ********* ");
        System.out.println("***********");
    }
}
