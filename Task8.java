import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        System.out.print("Please enter a sentence with digits: ");
        StringBuilder sp = new StringBuilder(Scanner());
        for (int i = sp.length() - 1; i >= 0; i--) {
            char c = sp.charAt(i);
            if (c >= '0' && c <= '9') {
                sp.setCharAt(i, '*');
            }
        }
        System.out.println(sp);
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

