package ee.mainor.level1;

import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final Random random = new Random();

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public long createGame() {
        int secretNumber = random.nextInt(100) + 1;
        Game game = new Game(secretNumber);
        gameRepository.save(game);
        return game.getId();
    }

    public String guess(long gameId, int number) {
        Optional<Game> optionalGame = gameRepository.findById(gameId);

        if (optionalGame.isEmpty()) {
            return "Game not found";
        }

        Game game = optionalGame.get();
        game.increaseAttempts();

        String result;
        if (game.getSecretNumber() < number) {
            result = "Nr is smaller";
        } else if (game.getSecretNumber() > number) {
            result = "Nr is bigger";
        } else {
            result = "Correct, it took you " + game.getAttempts() + " times";
        }

        gameRepository.save(game);
        return result;
    }
}