package algos;

import models.Move;
import models.Board;
import models.ECellState;

public class ClassicWinningAlgo implements IWinningAlgo {

  @Override
  public boolean checkWin(Board board, Move move) {
    int row = move.getCell().getRow();
    int col = move.getCell().getCol();
    char symbol = move.getPlayer().getSymbol();
    int size = board.getSize();

    //check row 
    boolean win = true;
    for (int j = 0; j < size; j++) {
      if (board.getCell(row, j).getCellState().equals(ECellState.EMPTY) ||
          board.getCell(row, j).getPlayer().getSymbol() != symbol) {
        win = false;
        break;
      }
    }
    if (win)
      return true;

    //check col
    win = true;
    for (int i = 0; i < size; i++) {
      if (board.getCell(i, col).getCellState().equals(ECellState.EMPTY) ||
          board.getCell(i, col).getPlayer().getSymbol() != symbol) {
        win = false;
        break;
      }
    }
    if (win)
      return true;

    //check main diagonal
    if (row == col) {
      win = true;
      for (int i = 0; i < size; i++) {
        if (board.getCell(i, i).getCellState().equals(ECellState.EMPTY) ||
            board.getCell(i, i).getPlayer().getSymbol() != symbol) {
          win = false;
          break;
        }
      }
      if (win)
        return true;
    }

    //check anti-diagonal
    if (row + col == size - 1) {
      win = true;
      for (int i = 0; i < size; i++) {
        int j = size - 1 - i;
        if (board.getCell(i, j).getCellState().equals(ECellState.EMPTY) ||
            board.getCell(i, j).getPlayer().getSymbol() != symbol) {
          win = false;
          break;
        }
      }
      if (win)
        return true;
    }

    return false;
  }

}
