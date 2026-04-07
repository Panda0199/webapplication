package ee.mainor.level1;

public class Game {
    private final long id;
    private final int secretNumber;
    private int attempts;

    public Game(long id, int secretNumber) {
        this.id = id;
        this.secretNumber = secretNumber;
        this.attempts = 0;
    }

    public long getId() {
        return id;
    }

    public int getSecretNumber() {
        return secretNumber;
    }

    public int getAttempts() {
        return attempts;
    }

    public void increaseAttempts() {
        attempts++;
    }
}
