package strategy;
import models.Board;
import models.Move;
import models.Player;

public interface IMoveStrategy {
  public Move makeMove(Board board, Player player);
}
  