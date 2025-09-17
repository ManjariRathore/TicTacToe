package models;

import strategy.IMoveStrategy;

public class Player {
  private String name;
  private char symbol;
  private IMoveStrategy moveStrategy;

  public Player(String name, char symbol, IMoveStrategy moveStrategy) {
    this.name = name;
    this.symbol = symbol;
    this.moveStrategy = moveStrategy;
  }

  public Move makeMove(Board board) {
    return moveStrategy.makeMove(board, this);
  }

  public String getName() {
    return this.name;
  }

  public char getSymbol() {
    return this.symbol;
  }

  public void setName(String name) {
    this.name = name;
  } 

  
}
