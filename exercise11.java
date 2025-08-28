package chapter01.Exercises;

public class exercise11 {
    public static void main(String[] args) {
        double birthRatePerSecond = 7;
        double deathRatePerSecond = 13;
        double immigrationRatePerSecond = 45;

        double currentPopulation = 312032486;
        double annualIncrease;

        double secondOfTheYear = 60 * 60 * 24 * 365;

        double birthRatePerYear = secondOfTheYear / birthRatePerSecond;
        double deathRatePerYear = secondOfTheYear / deathRatePerSecond;
        double immigrationPerYear = secondOfTheYear / immigrationRatePerSecond;

        annualIncrease = birthRatePerYear - deathRatePerYear + immigrationPerYear;

        System.out.println("2026 population :" + (int)(currentPopulation + (annualIncrease*1)*100/100.0));
        System.out.println("2027 population :" + (int)(currentPopulation + (annualIncrease*2)));
        System.out.println("2028 population :" + (int)(currentPopulation + (annualIncrease*3)));
        System.out.println("2029 population :" + (int)(currentPopulation + (annualIncrease*4)));
        System.out.println("2030 population :" + (int)(currentPopulation + (annualIncrease*5)));

    }
}
