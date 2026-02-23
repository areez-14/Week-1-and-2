import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the length of the side:");
        int side = in.nextInt();
        int perimeter = 4 * side;
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
    }
}
