package pt.up.fe.blindfolded.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NPCObjectTest {

    private NPCObject npcObject;

    @BeforeEach
    void setUp() {
        // Create an NPCObject with initial coordinates and a name
        npcObject = new NPCObject(1, 2, "Random");
    }

    @Test
    void testNPCObjectInitialization() {
        // Verify the initial position and name
        assertEquals(1, npcObject.getX());
        assertEquals(2, npcObject.getY());
        assertEquals("Random", npcObject.getName());
    }

}


