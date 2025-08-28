package chapter01.Exercises;

public class exercise09 {
    public static void main(String[] args) {

        double width;
        double height;
        double perimeter;
        double area;

        width = 4.5;
        height = 7.9;
        perimeter = 2 * (width + height);
        area = width * height;

        System.out.println("Perimeter of Rectangle: " + perimeter +
                "\n" + "Area of rectangle: " + (int)(area*100)/100.0);
    }
}
