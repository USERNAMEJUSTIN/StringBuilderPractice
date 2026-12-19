import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        int choice = 0;
        StringBuilder sp = new StringBuilder("Hello");
        while (choice != 6) {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete Character");
            System.out.println("4. Reverse Text");
            System.out.println("5. Show Text");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = ScannerI();
            if (choice == 1) {
                System.out.println("Enter the text that you want to add to the end");
                sp.append(" ").append(Scanner());
            } else if (choice == 2) {
                while (true) {
                    System.out.println("Please enter the position and the text that you want to insert");
                    int insert = ScannerI();
                    String textInsert = Scanner();
                    if (insert >= 0 && insert <= sp.length()) {
                        sp = sp.insert(insert, textInsert);
                        break;
                    } else {
                        System.out.println("Invalid position");
                    }
                }
            } else if (choice == 3) {
                while (true) {
                    System.out.println("Enter the index of the letter");
                    int index = ScannerI();
                    if (index >= 0 && index <= sp.length() - 1) {
                        sp = sp.deleteCharAt(index);
                        break;
                    } else {
                        System.out.println("Invalid index");
                    }
                }

            } else if (choice == 4) {
                sp = sp.reverse();
            } else if (choice == 5) {
                System.out.println(sp);
            }
        }
        System.out.println("GoodBye!");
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
