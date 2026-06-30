import java.util.Scanner;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;

public class Game {
    GameOptions gameOptions = new GameOptions();

    public void optionHelper(InputHandler scan, String exitDisplay) {
        boolean exitOptions = false;
        while(!exitOptions) {
            System.out.println("Available options: ");
            System.out.printf("""
                            a- Change game duration (currently %d seconds)
                            b- set lower bound (currently %d)
                            c- set upper bound (currently %d)
                            d- closeness hint - %s
                            e- cheats - %s
                            f- exit options
                            """,
                    gameOptions.gameDurationSeconds,
                    gameOptions.lowerBound,
                    gameOptions.upperBound,
                    gameOptions.enableCloseness,
                    gameOptions.enableCheats
            );
            System.out.print("> ");

            switch (scan.next().toLowerCase()) {
                case "a": {
                    System.out.printf("Enter new game duration (currently %d seconds): ", gameOptions.gameDurationSeconds);
                    gameOptions.gameDurationSeconds = Integer.decode(scan.next());
                    break;
                }
                case "b": {
                    System.out.printf("Enter new lower bound (currently %d): ", gameOptions.lowerBound);
                    gameOptions.lowerBound = Integer.decode(scan.next());
                    break;
                }
                case "c": {
                    System.out.printf("Enter new upper bound (currently %d): ", gameOptions.upperBound);
                    gameOptions.upperBound = Integer.decode(scan.next());
                    break;
                }
                case "d": {
                    gameOptions.enableCloseness = !gameOptions.enableCloseness;
                    break;
                }
                case "e": {
                    gameOptions.enableCheats = !gameOptions.enableCheats;
                    break;
                }
                case "f": {
                    exitOptions = true;
                    break;
                }
            }
        }

        System.out.println(exitDisplay);
    }

    public boolean start(InputHandler scan) throws InterruptedException {
        boolean[] result = {false};
        CountDownLatch latch = new CountDownLatch(1);

        GameThread gameThread = new GameThread(gameOptions, scan, result, latch);

        /* schedule new timer so we can interrupt the main loop of the game */
        new Timer().schedule(new GameTimer(gameThread), (gameOptions.gameDurationSeconds * 1000L) );


        gameThread.start();
        latch.await();

        return result[0];

    }
}
