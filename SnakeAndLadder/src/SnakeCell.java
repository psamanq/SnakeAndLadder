public class SnakeCell extends Cell {
    private int tailPosition;

    public SnakeCell(int position, int tailPosition) {
        super(position);
        this.tailPosition = tailPosition;
    }

    @Override
    public int landHere() {
        return tailPosition;
    }
}
