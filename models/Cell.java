package models;
public class Cell {

  private int row;
  private int col;
  private Player player;
  private ECellState cellState;

  public Cell(int row, int col) {
    this.row = row;
    this.col = col;
    this.cellState = ECellState.EMPTY;
  }
  public int getRow() {
    return this.row;
  }

  public int getCol() {
    return this.col;
  }
  public Player getPlayer() {
    return this.player;
  }

  public void setPlayer(Player player) {
    this.player = player;
    this.cellState = ECellState.FILLED;
  }
  public ECellState getCellState() {
    return this.cellState;
  }

}
