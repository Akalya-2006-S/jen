import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            int sum = 0;
            System.out.println("Enter the elements:");
            for (int i = 0; i < n; i++) {
                sum += sc.nextInt();
            }

            System.out.println("Sum of elements = " + sum);
        }
    }
}
