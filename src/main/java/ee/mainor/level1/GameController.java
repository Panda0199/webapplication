package ee.mainor.level1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/game")
    public long createGame() {
        return gameService.createGame();
    }

    @GetMapping("/game/{gameId}/guess/{number}")
    public String guess(@PathVariable long gameId, @PathVariable int number) {
        return gameService.guess(gameId, number);
    }
}