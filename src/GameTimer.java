import java.util.TimerTask;

public class GameTimer extends TimerTask {
    private final GameThread gameThread;

    public GameTimer(GameThread gameThread) {
        this.gameThread = gameThread;
    }

    @Override
    public void run() {
        gameThread.interrupt();
    }
}
