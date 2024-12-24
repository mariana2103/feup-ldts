package pt.up.fe.blindfolded.model.game.elements.gameObjects;

public class ObjectFactory {
    public static Object createObject(char type, int x, int y, char link) {
        return switch (type) {
            case 'K' -> new Key(x, y, link);
            case 'S' -> new Shovel(x, y, link);
            case 'V' -> new Vaccum(x, y, link);
            case 'I' -> new InfoObject(x, y);
            case 'F' -> new Leash(x, y, link);
            case 'L' -> new Lock(x, y, link);
            default -> throw new IllegalArgumentException("Unknown character type: " + type);
        };
    }
}