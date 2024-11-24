package Model;

import com.googlecode.lanterna.screen.TerminalScreen;

import java.io.IOException;

public class Winston extends Element{
    private static Winston instance;

    private Winston(int x, int y) {super(x, y);}

    //
            // Move methods
            public void moveUp() {
                this.setY(this.getY() - 1); // Decrement y to move up
            }

            public void moveDown() {
                this.setY(this.getY() + 1); // Increment y to move down
            }

            public void moveLeft() {
                this.setX(this.getX() - 1); // Decrement x to move left
            }

            public void moveRight() {this.setX(this.getX() + 1); // Increment x to move right
            }

            public static Winston getInstance() {
                if (instance == null) {
                    instance = new Winston(10, 10);
                }
                return instance;
            }

    @Override
    public void draw(GameObject model, TerminalScreen screen) throws IOException {

    }

}

