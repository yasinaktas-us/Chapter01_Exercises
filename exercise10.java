package chapter01.Exercises;

public class exercise10 {
    public static void main(String[] args) {

        double rangeKilometer;
        double rangeMile;
        double averageSpeed;

        rangeKilometer = 14.0;
        rangeMile = rangeKilometer * (1 / 1.6);

        averageSpeed = (rangeMile * ((45 * 60) + 30)) / 3600;  // mile * 45 min 30 sec / 60 min(sec)

        System.out.println("Average Speed: " + ((int) (averageSpeed * 100) / 100.0) + " mp/h");
    }
}
