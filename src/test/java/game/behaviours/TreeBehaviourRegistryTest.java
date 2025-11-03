package game.behaviours;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Tree;
import game.grounds.YewBerrySapling;
import game.grounds.YewBerryTree;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TreeBehaviourRegistryTest {

    // Dummy behaviours for testing
    static class DummyBehaviourA implements TreeBehaviour {
        public String tick(Tree tree, Location location) {
            return "";
        }
    }
    static class DummyBehaviourB implements TreeBehaviour {
        public String tick(Tree tree, Location location) {
            return "";
        }
    }

    @AfterEach
    void clearRegistry() throws Exception {
        // Reset the registry using reflection (since it's private static)
        var field = TreeBehaviourRegistry.class.getDeclaredField("registry");
        field.setAccessible(true);
        ((java.util.Map<?, ?>) field.get(null)).clear();
    }

    /** Test that key() formats correctly */
    @Test
    void testKeyFormat() {
        String result = TreeBehaviourRegistry.key("Planes", YewBerrySapling.class);
        assertEquals("Planes:YewBerrySapling", result);
    }

    /** Test registration and retrieval of behaviours */
    @Test
    void testRegisterAndRetrieveBehaviour() {
        DummyBehaviourA behaviourA = new DummyBehaviourA();
        DummyBehaviourB behaviourB = new DummyBehaviourB();

        TreeBehaviourRegistry.register("Planes", YewBerrySapling.class, behaviourA, behaviourB);

        List<TreeBehaviour> behaviours =
                TreeBehaviourRegistry.getBehaviour("Planes", YewBerrySapling.class);

        assertNotNull(behaviours);
        assertEquals(2, behaviours.size());
        assertTrue(behaviours.contains(behaviourA));
        assertTrue(behaviours.contains(behaviourB));
    }

    /** Test registry overwriting old entries with new behaviours */
    @Test
    void testOverwriteExistingEntry() {
        DummyBehaviourA behaviourA = new DummyBehaviourA();
        DummyBehaviourB behaviourB = new DummyBehaviourB();

        TreeBehaviourRegistry.register("Forest", YewBerryTree.class, behaviourA);
        TreeBehaviourRegistry.register("Forest", YewBerryTree.class, behaviourB);

        List<TreeBehaviour> behaviours =
                TreeBehaviourRegistry.getBehaviour("Forest", YewBerryTree.class);

        // Should only contain the new behaviour (behaviourB)
        assertNotNull(behaviours);
        assertEquals(1, behaviours.size());
        assertEquals(behaviourB, behaviours.get(0));
    }

    /** Test getBehaviour returns null when nothing is registered */
    @Test
    void testGetBehaviourReturnsNullIfNotRegistered() {
        List<TreeBehaviour> behaviours =
                TreeBehaviourRegistry.getBehaviour("UnknownMap", YewBerryTree.class);

        assertNull(behaviours);
    }

    /** Test registering with no behaviours */
    @Test
    void testRegisterNoBehaviour() {
        TreeBehaviourRegistry.register("Forest", YewBerrySapling.class);

        List<TreeBehaviour> behaviours =
                TreeBehaviourRegistry.getBehaviour("Forest", YewBerrySapling.class);

        assertNotNull(behaviours);
        assertTrue(behaviours.isEmpty());
    }

    /** Test multiple maps having separate behaviour sets */
    @Test
    void testIndependentMapEntries() {
        DummyBehaviourA behaviourA = new DummyBehaviourA();
        DummyBehaviourB behaviourB = new DummyBehaviourB();

        TreeBehaviourRegistry.register("Forest", YewBerrySapling.class, behaviourA);
        TreeBehaviourRegistry.register("Planes", YewBerrySapling.class, behaviourB);

        List<TreeBehaviour> forestBehaviours =
                TreeBehaviourRegistry.getBehaviour("Forest", YewBerrySapling.class);
        List<TreeBehaviour> planesBehaviours =
                TreeBehaviourRegistry.getBehaviour("Planes", YewBerrySapling.class);

        assertNotEquals(forestBehaviours, planesBehaviours);
        assertEquals(behaviourA, forestBehaviours.get(0));
        assertEquals(behaviourB, planesBehaviours.get(0));
    }

    /** Test that same tree class can appear in multiple maps without conflict */
    @Test
    void testSameTreeInDifferentMaps() {
        DummyBehaviourA forestBehaviour = new DummyBehaviourA();
        DummyBehaviourA planesBehaviour = new DummyBehaviourA();

        TreeBehaviourRegistry.register("Forest", YewBerryTree.class, forestBehaviour);
        TreeBehaviourRegistry.register("Planes", YewBerryTree.class, planesBehaviour);

        assertEquals(forestBehaviour,
                TreeBehaviourRegistry.getBehaviour("Forest", YewBerryTree.class).get(0));
        assertEquals(planesBehaviour,
                TreeBehaviourRegistry.getBehaviour("Planes", YewBerryTree.class).get(0));
    }

    /** Test invalid inputs, map name null or empty */
    @Test
    void testInvalidInputs() {
        DummyBehaviourA behaviour = new DummyBehaviourA();

        assertDoesNotThrow(() -> TreeBehaviourRegistry.register(null, YewBerryTree.class, behaviour));
        assertDoesNotThrow(() -> TreeBehaviourRegistry.register("", YewBerryTree.class, behaviour));
    }
}
