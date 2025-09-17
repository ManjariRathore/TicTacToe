package algos;

import models.Move;
import models.Board;

public interface IWinningAlgo {
  boolean checkWin(Board board, Move move);
}
