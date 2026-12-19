import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        System.out.print("Please enter a positive integer: ");
        StringBuilder input = new StringBuilder();
        int inte = ScannerI();
        if (inte < 1) {
            System.out.println("Invalid number");
            return;
        }
        for (int i = 1; i <= inte; i++) {
            input.append(i);
            if(i < inte){
                input.append(", ");
            }
        }
        System.out.println("Result: " + input);
        System.out.println("");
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
