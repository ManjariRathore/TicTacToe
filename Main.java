
import java.util.List;

import algos.ClassicWinningAlgo;
import models.Board;
import models.Player;
import strategy.EasyBotStrategy;
import strategy.HumanMoveStrategy;

public class Main {
    public static void main(String[] args) {
        //players
        Player bot = new Player("Shivam", 'X', new EasyBotStrategy());
        Player human = new Player("Koro", 'O', new HumanMoveStrategy());

        //initialize game
        Game game = new Game(new Board(3), List.of(bot,human), new ClassicWinningAlgo());

        //start the game
        game.start();
    }
  
}
