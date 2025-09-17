import java.util.List;

import algos.IWinningAlgo;
import models.Board;
import models.EGameState;
import models.Move;
import models.Player;

public class Game {

  private Board board;
  private int moveCount;
  private EGameState state;
  private List<Player> players;
  private int currentPlayerIndex;
  private IWinningAlgo winningAlgo;

  public Game(Board board, List<Player> players, IWinningAlgo winningAlgo) {
    this.board = board;
    this.players = players;
    this.currentPlayerIndex = 0;
    this.winningAlgo = winningAlgo;
    this.state = EGameState.IN_PROGRESS;
  }

  public Board getBoard() {
    return this.board;
  }

  public EGameState getState() {
    return this.state;
  }

  public List<Player> getPlayers() {
    return this.players;
  }

  public Player getCurrentPlayer() {
    return this.players.get(this.currentPlayerIndex);
  }


  public void switchToNextPlayer() {
    this.currentPlayerIndex = (this.currentPlayerIndex + 1) % this.players.size();
  }

  public IWinningAlgo getWinningAlgo() {
    return this.winningAlgo;
  }

  public void displayBoard() {
    this.board.displayBoard();
  }

  private boolean isBoardFull() {
    return moveCount == board.getSize() * board.getSize();
  }

  private void applyMove(Move move) {
    int row = move.getCell().getRow();
    int col = move.getCell().getCol();
    board.getCell(row, col).setPlayer(move.getPlayer());
  }

  public void start() {
    while(state.equals(EGameState.IN_PROGRESS)) {
      System.out.println("Current Player: " + getCurrentPlayer().getName());
      boolean moveMade = makeMove();
      if (!moveMade) {
        System.out.println("Please try again, " + getCurrentPlayer().getName());
      }
      displayBoard();
    }
  }
  private boolean makeMove() {

    Move move = getCurrentPlayer().makeMove(board);
    if(move == null)return false;

    moveCount++;
    applyMove(move);

    if (winningAlgo.checkWin(board, move)) {
      this.state = EGameState.ENDED;
      System.out.println("Player " + move.getPlayer().getName() + " wins!");
    }
    else if (isBoardFull()) {
      this.state = EGameState.DRAW;
      System.out.println("The game is a draw!");
    }
    switchToNextPlayer();
    return true;
  }

}
