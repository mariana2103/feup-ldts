package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObjectFactoryTest {

    @Test
    void testCreateKey() {
        // Test creation of Key object
        Key key = (Key) ObjectFactory.createObject('K', 1, 2, 'A');
        assertNotNull(key);
        assertEquals(1, key.getX());
        assertEquals(2, key.getY());
        assertEquals('A', key.getLink());
    }

    @Test
    void testCreateShovel() {
        // Test creation of Shovel object
        Shovel shovel = (Shovel) ObjectFactory.createObject('S', 3, 4, 'B');
        assertNotNull(shovel);
        assertEquals(3, shovel.getX());
        assertEquals(4, shovel.getY());
        assertEquals('B', shovel.getLink());
    }

    @Test
    void testCreateVaccum() {
        // Test creation of Vaccum object
        Vaccum vaccum = (Vaccum) ObjectFactory.createObject('V', 5, 6, 'C');
        assertNotNull(vaccum);
        assertEquals(5, vaccum.getX());
        assertEquals(6, vaccum.getY());
        assertEquals('C', vaccum.getLink());
    }

    @Test
    void testCreateInfoObject() {
        // Test creation of InfoObject
        InfoObject infoObject = (InfoObject) ObjectFactory.createObject('I', 7, 8, 'D');
        assertNotNull(infoObject);
        assertEquals(7, infoObject.getX());
        assertEquals(8, infoObject.getY());
    }

    @Test
    void testCreateLeash() {
        // Test creation of Leash object
        Leash leash = (Leash) ObjectFactory.createObject('F', 9, 10, 'E');
        assertNotNull(leash);
        assertEquals(9, leash.getX());
        assertEquals(10, leash.getY());
        assertEquals('E', leash.getLink());
    }

    @Test
    void testCreateObjectWithUnknownType() {
        // Test that an exception is thrown for an unknown character type
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ObjectFactory.createObject('X', 0, 0, 'F');
        });
        assertEquals("Unknown character type: X", exception.getMessage());
    }
}
