package models;
import java.util.List;
import java.util.ArrayList;

public class Board {
  private int size;
  private List<List<Cell>> board;
  public Board(int size) {
    this.size = size;
    this.board = initializeBoard(size);
  }
  
  public int getSize() {
    return this.size;
  }
  public List<List<Cell>> getBoard() {
    return this.board;
  }
  public Cell getCell(int row, int col) {
    if (row < 0 || row >= size || col < 0 || col >= size) {
      throw new IllegalArgumentException("Invalid cell position");
    }
    return board.get(row).get(col);
  }

  private List<List<Cell>> initializeBoard(int size) {
    List<List<Cell>> board = new ArrayList<>();
    for (int i = 0; i < size; i++) {
      List<Cell> row = new ArrayList<>();
      for (int j = 0; j < size; j++) {
        row.add(new Cell(i, j));
      }
      board.add(row);
    }
    return board;
  }

  public void displayBoard(){
    for (int i = 0; i < size; i++) {
      for (int j = 0; j < size; j++) {
        if(getCell(i, j).getCellState().equals(ECellState.EMPTY)) System.out.print("-"+" ");
        else System.out.print(getCell(i, j).getPlayer().getSymbol() + " ");
      }
      System.out.println();
    }
  }
}
