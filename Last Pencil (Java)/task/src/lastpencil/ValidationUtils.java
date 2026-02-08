package lastpencil;

import java.util.Scanner;

public class ValidationUtils {


    public static Integer isNumeric() {
        Scanner sc = new Scanner(System.in);
        String number;

        while (true) {
            number = sc.nextLine();

            if (!number.matches("\\d+")) {
                System.out.println("The number of pencils should be numeric");
                continue;
            }

            if (Integer.parseInt(number) <= 0) {
                System.out.println("The number of pencils should be positive");
                continue;
            }

            break;
        }


        return Integer.parseInt(number);
    }

    public static String isValidPlayer(String player) {
        Scanner sc = new Scanner(System.in);
        while (!player.equals("John") && !player.equals("Jack")) {
            System.out.println("Choose between 'John' and 'Jack'");
            player = sc.nextLine();
        }


        return player;
    }

    public static Integer isValidPencilAmount() {
        Scanner sc = new Scanner(System.in);
        String number;
        int integerNumber;

        while (true) {
            number = sc.nextLine();

            if (!number.matches("\\d+")) {
                System.out.println("Possible values: '1', '2' or '3'");
                continue;
            }

            integerNumber = Integer.parseInt(number);

            if (integerNumber != 1 && integerNumber != 2 && integerNumber != 3) {
                System.out.println("Possible values: '1', '2' or '3'");
                continue;
            }

            break;
        }

        return integerNumber;
    }


}
