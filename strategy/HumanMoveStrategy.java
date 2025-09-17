package strategy;
import java.util.Scanner;

import models.Cell;
import models.ECellState;
import models.Move;
import models.Board;
import models.Player;

public class HumanMoveStrategy implements IMoveStrategy {
  private final static Scanner sc = new Scanner(System.in);

  @Override
  public Move makeMove(Board board, Player player) {
    //ask player to make move 
    System.out.println("It is Player " + player.getName() + "'s turn. ");
    //get row
    System.out.println("please enter the row index : ");
    int row = sc.nextInt();
    //get col
    System.out.println("please enter the col index : ");
    int col = sc.nextInt();

    try {
      Cell cell = board.getCell(row, col);
      if (cell.getCellState().equals(ECellState.EMPTY)) {
        Move move = new Move(cell, player);
        return move;
      } else {
        System.out.println("Cell is already filled, try again.");
        return null;
      }
    } catch (Exception e) {
      System.out.println("Invalid move. Please try again.");
      return null;
    }
  }
}
