import java.util.Scanner;

/*
Originally intended to solve concurrency problems, i can't tell if this makes a difference
 */
public class InputHandler {
    Scanner scan;

    public InputHandler() {
        this.scan = new Scanner(System.in);
    }

    public synchronized String next(){
        return scan.next();
    }

    public synchronized String nextLine() {
        return scan.nextLine();
    }

    public synchronized boolean hasNextLine() {
        return scan.hasNextLine();
    }

    public boolean hasNext() {
        return scan.hasNext();
    }


    public void close() {
        scan.close();
    }
}
