import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        System.out.print("Please enter a sentence: ");
        StringBuilder sp = new StringBuilder(Scanner());
        for (int i = sp.length() - 1; i >= 0; i--) {
            if (sp.charAt(i) == ' ') {
                sp.deleteCharAt(i);
            }
        }
        System.out.println("Result: " + sp);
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
