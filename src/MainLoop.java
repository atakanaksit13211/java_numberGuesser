import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;

public class MainLoop {
    static String greet = """
            +=====================================================+
            |                   Number Guesser                    |
            |                (time limit edition)                 |
            +~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~+
            |            Please use a real terminal.              |
            |     the built in console is buggy and randomly      |
            |                doesn't take input.                  |
            | your text getting overwritten as you type is normal |
            +~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~+
            |  either type 'start' to start or type 'options' to  |
            |    change game options. type 'exit' to exit game.   |
            +=====================================================+
            this box is hard to type on so i'm going to say it here:
            if you're on the default terminal (run) it's buggy and probably not a real terminal.
            When typing, the print somehow overwrites it and the value gets lost somehow.
            Under Linux a regular terminal (xterm, alacritty and foot ) works fine so i assume
            this is something wrong with IntelliJ.""";



    public static void main(String[] args) throws IOException {
        InputHandler scan = new InputHandler();
        System.out.println(greet);

        Game game = new Game();
        boolean winStatus = false;
        int[] winArray = {0,0};
        boolean startedGame = false;
        boolean exit = false;

        while(!exit) {
            System.out.print("> ");

            switch (scan.next().toLowerCase()) {
                case "options", "option", "o":{
                    game.optionHelper(scan, greet);
                    break;
                }
                case "play", "start", "s", "y", "yes":{
                    try {
                        startedGame = true;
                        winArray = game.start(scan);
                        winStatus = winArray[0] > 0;
                    } catch (InterruptedException e) {
                        break;
                    }
                    break;
                }
                case "exit", "e", "x", "n", "no": {
                    exit = true;
                    scan.close();
                    System.in.close();
                    System.out.close();
                    System.exit(0);
                    break;
                }
            }

            if (startedGame) {
                startedGame = false;
                System.out.println(greet);
                String winLoseStr = (winStatus?"won!":"lost :( The number was " + winArray[1] + ".");
                System.out.printf("You just %s Would you like to play again? [Y/n] ", winLoseStr);
            }


        }
    }


}
