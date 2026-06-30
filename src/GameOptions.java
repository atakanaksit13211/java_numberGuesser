public class GameOptions {
    public int gameDurationSeconds;
    public int lowerBound;
    public int upperBound;
    public boolean enableCloseness;
    public boolean enableCheats;

    public GameOptions() {
        gameDurationSeconds = 15;
        lowerBound = 0;
        upperBound = 100;
        enableCloseness = true;
        enableCheats = false;
    }

    public GameOptions(int gameDurationSeconds, int lowerBound, int upperBound, boolean enableCloseness, boolean enableCheats) {
        this.gameDurationSeconds = gameDurationSeconds;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.enableCloseness = enableCloseness;
        this.enableCheats = enableCheats;
    }
}
