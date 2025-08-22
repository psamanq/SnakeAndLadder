public class LadderCell extends Cell {
    private int topPosition;

    public LadderCell(int position, int topPosition) {
        super(position);
        this.topPosition = topPosition;
    }

    @Override
    public int landHere() {
        return topPosition;
    }
}
