public abstract class Cell {
    protected int position;

    public Cell(int position) {
        this.position = position;
    }

    public abstract int landHere();
}
