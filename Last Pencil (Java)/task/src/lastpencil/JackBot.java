package lastpencil;

import java.util.concurrent.ThreadLocalRandom;

public class JackBot {

    public static int takePencils(int totalPencils) {
        int pencilsTaken;

        if (totalPencils == 1) {
            pencilsTaken = 1;
        } else if (totalPencils % 4 == 1) {
            pencilsTaken = ThreadLocalRandom.current().nextInt(1, 4);
        } else if (totalPencils % 4 == 2) {
            pencilsTaken = 1;
        } else if (totalPencils % 4 == 3) {
            pencilsTaken = 2;
        } else {
            pencilsTaken = 3;
        }

        System.out.println(pencilsTaken);
        return pencilsTaken;
    }

}
