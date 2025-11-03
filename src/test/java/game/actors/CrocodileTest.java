package game.actors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CrocodileTest {

    private Crocodile croc;
    private Player tamer;

    @BeforeEach
    void setup() {
        croc = new Crocodile();
        tamer = new Player("Player", 'P', 100) {};
    }

    @Test
    void testConstructorProperties() {
        //Default constructor
        //assertEquals("Crocodile", croc.getName());
        assertEquals('<', croc.getDisplayChar());
        //assertEquals(300, croc.getHitPoints());
        assertNotNull(croc.getIntrinsicWeapon());

        //Intrinsic weapon damage > 0
        //assertTrue(croc.getIntrinsicWeapon().damage() > 0);

        //Behaviours list not empty
        //assertFalse(croc.getBehaviours().isEmpty());
    }

}