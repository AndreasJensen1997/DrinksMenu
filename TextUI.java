import java.util.Scanner;

class TextUI {

    public static int promptInt(String message) {
        Scanner scan = new Scanner(System.in);

        System.out.print(message);
        int input = Integer.parseInt(scan.nextLine());
        return input;

    }


}