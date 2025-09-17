package strategy;

import java.util.List;

import models.Cell;
import models.Move;
import models.Board;
import models.Player;
import models.ECellState;

public class EasyBotStrategy implements IMoveStrategy {

  @Override
  public Move makeMove(Board board, Player player) {
    for (List<Cell> rowCell : board.getBoard()) {
      for (Cell cell : rowCell) {
        if (cell.getCellState().equals(ECellState.EMPTY)) {
          return new Move(cell, player);
        }
      }
    }
    return null;
  }

}
