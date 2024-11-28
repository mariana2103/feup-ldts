package pt.up.fe.blindfolded;

import java.io.IOException;


public class Main {
    public static void main(String[] args) throws IOException {
        Game game = new Game();
        game.draw();
        boolean gameRunner = true;

        while (gameRunner) {
            gameRunner = game.run();
        }
    }
}