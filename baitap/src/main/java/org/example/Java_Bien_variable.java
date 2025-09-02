package org.example;

public class Java_Bien_variable {
    //Hằng số(Constant): những giá trị không bao giờ thay đổi trong suốt quá trình sử dụng, là một giá trị bất biến trong chương trình.
    public static final int Hour_of_day = 24;
    public static final String Chuoi= "Hello Day";

    public static void main(String[] args)
    {
        //Biến số(Variable): giá trị thay đổi linh hoạt
        int localVarible1 = 20;
        float localVarible2 = 50.4f;
        System.out.println("Giá trị của biến localVariable1 = " + localVarible1);
        System.out.println("Giá trị của biến localVariable2 = " + localVarible2);

        //Hằng số
        System.out.println("Một ngày có: " + Hour_of_day + " giờ");
        System.out.println(Chuoi);
    }







}
