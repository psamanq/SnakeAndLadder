public abstract class Player {
    protected String name;
    protected int position = 0;

    public Player(String name) {
        this.name = name;
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void move(int steps) {
        if (position + steps <= 100) {
            position += steps;
        }
    }
}
