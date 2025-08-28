package chapter01.Exercises;

public class exercise08 {
    public static void main(String[] args) {


        double radius = 5.5;
        double perimeter;
        double area;
        final double PI = 3.14159; // Declare a constant

        perimeter = 2 * radius * PI;
        area = radius*radius*PI;

        System.out.println("Perimeter of Circle: " + (int)(perimeter*100)/100.0
        +"\n"+"Area of Circle: " + (int)(area*100)/100.0);
    }
}
