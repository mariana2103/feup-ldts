import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;
import java.io.IOException;

public class Winston {
    private static Position position;
    private static Winston instance;

    private Winston(int x, int y) {
        position = new Position(x, y);
    }

    public Position getPosition() {return position;} // Getter for position
    public void setPosition(Position position) {this.position = position;} // Setter for position

            // Move methods
            public void moveUp() {
                position.setY(position.getY() - 1); // Decrement y to move up
            }

            public void moveDown() {
                position.setY(position.getY() + 1); // Increment y to move down
            }

            public void moveLeft() {
                position.setX(position.getX() - 1); // Decrement x to move left
            }

            public void moveRight() {
                position.setX(position.getX() + 1); // Increment x to move right
            }

            // Draw method to render the "hero" - Winston :D on the screen
            public void draw(TerminalScreen screen) throws IOException {
                screen.setCharacter(position.getX(), position.getY(), TextCharacter.fromCharacter('X')[0]); // Draw 'X' at position
            }

            public static Winston getInstance() {
                    if (instance == null) {
                        instance = new Winston(10, 10);
                    }
                    return instance;
                }
            }

