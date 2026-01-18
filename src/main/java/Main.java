import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj zdanie: ");
        String zdanie = scanner.nextLine();

        String odwrocone = "";

        for (int i = zdanie.length() - 1; i >= 0; i--) {
            odwrocone += zdanie.charAt(i);
        }

        System.out.println("Odwrócone zdanie: " + odwrocone);
    }
}
