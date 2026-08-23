import java.util.Scanner;

public class Names {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Enter name: ");
            names[i] = sc.next();
        }

        for (String name : names) {
            System.out.println(name);
        }

        sc.close();
    }
}