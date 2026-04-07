package ee.mainor.level1;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class GameService {

    private final Map<Long, Game> games = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);
    private final Random random = new Random();

    public long createGame() {
        long gameId = nextId.getAndIncrement();
        int secretNumber = random.nextInt(100) + 1;
        games.put(gameId, new Game(gameId, secretNumber));
        return gameId;
    }

    public String guess(long gameId, int number) {
        Game game = games.get(gameId);

        if (game == null) {
            return "Game not found";
        }

        game.increaseAttempts();

        if (number > game.getSecretNumber()) {
            return "Nr is smaller";
        } else if (number < game.getSecretNumber()) {
            return "Nr is bigger";
        } else {
            return "Correct, it took you " + game.getAttempts() + " times";
        }
    }
}