package ee.mainor.level1;

import javax.persistence.*;

@Entity
@Table(name = "game")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "secret_number")
    private int secretNumber;

    private int attempts;

    public Game() {
    }

    public Game(int secretNumber) {
        this.secretNumber = secretNumber;
        this.attempts = 0;
    }

    public Long getId() {
        return id;
    }

    public int getSecretNumber() {
        return secretNumber;
    }

    public int getAttempts() {
        return attempts;
    }

    public void increaseAttempts() {
        this.attempts++;
    }
}