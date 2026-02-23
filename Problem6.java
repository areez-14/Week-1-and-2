import java.util.Scanner;

public class Problem6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter temperature in celcius:");
        double celcius = in.nextDouble();
        double farenheitResult = (celcius * 9 / 5) + 32;
        System.out.println("The " + celcius + " celcius is " + farenheitResult + " fahrenheit");
    }
}
