package game.actors;

import edu.monash.fit2099.demo.forest.Abilities;
import edu.monash.fit2099.demo.forest.WanderBehaviour;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.actors.attributes.Statistic;
import game.behaviours.AttackBehaviour;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testing for crocodile animal class
 */
class CrocodileTest {

    private Crocodile croc;
    private Player tamer;

    /**
     * Set up before testing
     */
    @BeforeEach
    void setup() {
        croc = new Crocodile();
        tamer = new Player("Player", 'P', 25) {};
    }

    /**
     * Test constructor properties
     */
    @Test
    void testConstructorProperties() {
        assertEquals("Crocodile (300/300)", croc.toString());

        //Display character
        assertEquals('<', croc.getDisplayChar());

        // Intrinsic weapon exists
        assertNotNull(croc.getIntrinsicWeapon());
    }

    /**
     * Tests behaviours assigned to crocodile
     */
    @Test
    void testBehaviours(){
        Collection<Behaviour> crocBehaviours = croc.getBehaviours();

        assertFalse(crocBehaviours.isEmpty());
        assertTrue(crocBehaviours.stream().anyMatch(b -> b.getClass().equals(AttackBehaviour.class)));
        assertTrue(crocBehaviours.stream().anyMatch(b -> b.getClass().equals(WanderBehaviour.class)));
    }

    /**
     * Tests hitpoints of crocodile
     */
    @Test
    void testHitPoints() {
        //Initial hit points
        assertEquals(300, croc.getAttribute(BaseAttributes.HEALTH));

        //Take damage
        croc.hurt(50);
        assertEquals(250, croc.getAttribute(BaseAttributes.HEALTH));

        //Heal
        croc.heal(20);
        assertEquals(270, croc.getAttribute(BaseAttributes.HEALTH));

        //Maximum health
        assertEquals(300, croc.getMaximumAttribute(BaseAttributes.HEALTH));
    }

    /**
     * Tests tameby for crocodile
     */
    @Test
    void testTameBy() {
        croc.tameBy(tamer);

        //Crocodile is now tamed
        assertTrue(croc.getTamed());

        //TAMED ability is enabled
        assertTrue(croc.hasAbility(Statistic.TAMED));
    }

}