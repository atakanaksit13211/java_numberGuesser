import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;


public class GameThread extends Thread {
    boolean uhhh;

    boolean[] result;
    GameOptions gameOptions;
    int random_number;
    final InputHandler scan;
    CountDownLatch latch;
    float remainingTime;

    public GameThread(GameOptions gameOptions, InputHandler scan, boolean[] result, CountDownLatch latch) {
        this.result = result;
        this.scan = scan;
        this.gameOptions = gameOptions;
        this.latch = latch;
        remainingTime = this.gameOptions.gameDurationSeconds;
    }

    @Override
    public void run() {

        /* Main game logic */
        Random random = new Random();
        int range = gameOptions.upperBound - gameOptions.lowerBound;
        random_number = gameOptions.lowerBound + random.nextInt(range);
        boolean printedPrompt = false;
        int userGuess = 0;

        try {
            while (true) {

                if(!printedPrompt) {

                //System.out.print("\u001B[A");
                System.out.printf("\r Remaining Time: %.1fs. Guess a number:", remainingTime);

                    //printedPrompt = true;
                }

                //System.out.print("#");
                //if(!nextLineThread.isAlive()){
                //    nextLineThread.start();
                //}
                if (!(System.in.available() == 0 )){
                    //System.out.print("*");
                    String tmp = scan.nextLine();
                    if(tmp.isEmpty()){
                        continue;
                    }
                    userGuess = Integer.decode(tmp);


                    if (userGuess != random_number) {
                        String upOrDown = "try going " + (userGuess>random_number?"lower":"higher");
                        String closeness_indicator = " You were off by " + Math.abs(userGuess - random_number) + ".";
                        String cheat_string = " btw, the number is " + random_number + "... You dirty cheater :P";
                        System.out.printf("\n\nYou said %s. %s. %s%s\n\n",
                                userGuess, upOrDown, gameOptions.enableCloseness ? closeness_indicator : "", gameOptions.enableCheats ? cheat_string : "");
                        //printedPrompt = false;
                    } else {
                        result[0] = true;
                        break;
                    }

                }

                printedPrompt = !printedPrompt;
                Thread.sleep(100);
                remainingTime -= 0.1F;
            }
        } catch (InterruptedException e) {
            System.out.println("\n\nTIME RAN OUT!");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        latch.countDown();

    }
}
