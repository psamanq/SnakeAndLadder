import java.util.Random;

public class Game {
    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Random random = new Random();

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.board = new Board();
        currentPlayer = player1;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Board getBoard() {
        return board;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public int rollDice() {
        return random.nextInt(6) + 1;
    }

    public String playTurn() {
        int diceRoll = rollDice();
        int oldPosition = currentPlayer.getPosition();
        currentPlayer.move(diceRoll);
        int movedPosition = currentPlayer.getPosition();

        String msg;

        if (movedPosition == oldPosition) {
            msg = currentPlayer.getName() + " rolled " + diceRoll + " but couldn't move from square " + oldPosition + ".";
            switchPlayer();
            return msg;
        }

        int finalPosition = board.checkPosition(movedPosition);
        currentPlayer.setPosition(finalPosition);

        msg = currentPlayer.getName() + " rolled " + diceRoll +
                ", started at square " + oldPosition +
                ", moved to square " + movedPosition;

        if (finalPosition != movedPosition) {
            msg += ", and landed on a " + (finalPosition > movedPosition ? "ladder" : "snake") +
                    " to square " + finalPosition;
        } else {
            msg += ".";
        }

        if (finalPosition == 100) {
            msg += "\n" + currentPlayer.getName() + " wins!";
        } else {
            switchPlayer();
        }

        return msg;

    }


    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public boolean GameOver() {
        return player1.getPosition() == 100 || player2.getPosition() == 100;
    }
    public void setCurrentPlayer(Player player) {
        this.currentPlayer = player;
    }

}