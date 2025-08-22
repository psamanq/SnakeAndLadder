import java.io.Serializable;

public class GameState implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int player1Position;
    private final int player2Position;
    private final boolean Player1Turn;

    public GameState(int player1Position, int player2Position, boolean Player1Turn) {
        this.player1Position = player1Position;
        this.player2Position = player2Position;
        this.Player1Turn = Player1Turn;
    }

    public int getPlayer1Position() {
        return player1Position;
    }

    public int getPlayer2Position() {
        return player2Position;
    }

    public boolean Player1Turn() {
        return Player1Turn;
    }
}
