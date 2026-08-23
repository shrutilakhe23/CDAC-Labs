import java.util.Scanner;

public class PositiveNumber {

    static void askForPositiveNumber() {

        Scanner sc = new Scanner(System.in);

        int number;

        do {
            System.out.print("Enter a positive number: ");
            number = sc.nextInt();

        } while (number <= 0);

        System.out.println("You entered: " + number);
    }

    public static void main(String[] args) {

        askForPositiveNumber();
    }
}