package pt.up.fe.blindfolded.controller;

import pt.up.fe.blindfolded.model.Winston;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class KeyHandler {
    private Winston winston;
    public KeyHandler(Winston winston) {
        this.winston = winston;}

    public void processKey(KeyStroke key){
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            switch (c) {
                case 'w': // Move up
                    winston.moveUp();
                    break;
                case 's': // Move down
                    winston.moveDown();
                    break;
                case 'a': // Move left
                    winston.moveLeft();
                    break;
                case 'd': // Move right
                    winston.moveRight();
                    break;
                case 'W': // Move up
                    winston.moveUp();
                    break;
                case 'S': // Move down
                    winston.moveDown();
                    break;
                case 'A': // Move left
                    winston.moveLeft();
                    break;
                case 'D': // Move right
                    winston.moveRight();
                    break;
            }
        }
        }
    }

