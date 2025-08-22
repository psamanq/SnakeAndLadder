import java.util.HashMap;
import java.util.Map;

public class Board {
    private Map<Integer, Cell> cells = new HashMap<>();

    public Board() {
        for (int i = 1; i <= 100; i++) {
            cells.put(i, new NormalCell(i));
        }
        addLadder(1, 38);
        addLadder(4, 14);
        addLadder(9, 31);
        addLadder(21, 42);
        addLadder(28, 84);
        addLadder(51, 67);
        addLadder(80, 100);
        addLadder(71, 91);

        addSnake(17, 7);
        addSnake(62, 19);
        addSnake(64, 60);
        addSnake(54, 34);
        addSnake(87, 24);
        addSnake(95, 75);
        addSnake(93, 73);
        addSnake(98, 79);
    }

    private void addLadder(int start, int end) {
        cells.put(start, new LadderCell(start, end));
    }

    private void addSnake(int start, int end) {
        cells.put(start, new SnakeCell(start, end));
    }

    public int checkPosition(int position) {
        if (position > 100) position = 100;
        if (position < 1) position = 1;
        Cell cell = cells.get(position);
        return (cell != null) ? cell.landHere() : position;
    }

    public Map<Integer, Cell> getCells() {
        return cells;
    }
}