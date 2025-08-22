public class NormalCell extends Cell {
    public NormalCell(int position) {
        super(position);
    }

    @Override
    public int landHere() {
        return position;
    }
}
