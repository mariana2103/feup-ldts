package Model;

public class Position {
    private static int x;
    private static int y;

    public Position(int x, int y) {
        Position.x = x;
        Position.y = y;
    }
    //getters
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    //setters
    public void setX(int x) {
        Position.x = x;
    }
    public void setY(int y) {
        Position.y = y;
    }

}

