import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        System.out.print("Please enter a word: ");
        StringBuilder input = new StringBuilder(Scanner());
        System.out.println("Original: " + input);
        StringBuilder reversed = new StringBuilder(input.reverse());
        System.out.println("Reversed: " + reversed);
    }
    public static int ScannerI() {
        Scanner input = new Scanner(System.in);
        return input.nextInt();
    }

    public static String Scanner() {
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }
}
