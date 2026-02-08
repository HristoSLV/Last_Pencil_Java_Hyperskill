package lastpencil;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("How many pencils would you like to use:");
        int pencils = ValidationUtils.isNumeric();

        System.out.println("Who will be the first (John, Jack):");
        String playerOne = ValidationUtils.isValidPlayer(sc.next());
        String playerTwo;

        if (playerOne.equals("John")) {
            playerTwo = "Jack";
        } else {
            playerTwo = "John";
        }

        boolean playerOneTurn = true;

        playerOneTurn = playGame(pencils, playerOneTurn, playerOne, playerTwo);

        if (playerOneTurn) {
            System.out.println(playerOne + " won!");
        } else {
            System.out.println(playerTwo + " won!");
        }

    }

    private static boolean playGame(int pencils, boolean playerOneTurn, String playerOne, String playerTwo) {
        while (pencils > 0) {
            System.out.println("|".repeat(pencils));

            if (playerOneTurn) {
                System.out.println(playerOne + "'s turn!");
                int pencilsRemoved;

                if (playerOne.equals("John")) {
                    pencilsRemoved = ValidationUtils.isValidPencilAmount();

                    while (pencilsRemoved > pencils) {
                        System.out.println("Too many pencils were taken");
                        pencilsRemoved = ValidationUtils.isValidPencilAmount();
                    }
                } else {
                    pencilsRemoved = JackBot.takePencils(pencils);
                }

                pencils -= pencilsRemoved;
                playerOneTurn = false;
            } else {
                System.out.println(playerTwo + "'s turn!");
                int pencilsRemoved;

                if (playerTwo.equals("John")) {
                    pencilsRemoved = ValidationUtils.isValidPencilAmount();

                    while (pencilsRemoved > pencils) {
                        System.out.println("Too many pencils were taken");
                        pencilsRemoved = ValidationUtils.isValidPencilAmount();
                    }
                } else {
                    pencilsRemoved = JackBot.takePencils(pencils);
                }

                pencils -= pencilsRemoved;
                playerOneTurn = true;
            }

        }
        return playerOneTurn;
    }


}
