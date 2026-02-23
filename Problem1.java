import java.util.Scanner;
public class Problem1{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter birth year:");
        int year = in.nextInt();
        int age = 2024 - year;
        System.out.println("Harry's age in 2024 is " + age);
    }
}
