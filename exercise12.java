package chapter01.Exercises;

public class exercise12 {
    public static void main(String[] args) {

        double rangeMile;
        double averageSpeedKilometer;
        double averageSpeedMile;

        rangeMile = 24;

        averageSpeedMile = 24 / ((double) ((1 * 60 * 60) + (45 * 60) + (35)) / 3600);   // [1hr (60*60) + 45min (45*60) + 35sec] / 1hr

        averageSpeedKilometer = averageSpeedMile * 1.6;

        System.out.println("Average Speed: " + ((int) averageSpeedKilometer * 100) / 100.0 + "km/h");

    }
}
