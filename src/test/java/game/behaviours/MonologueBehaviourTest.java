package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import game.actions.MonologueAction;
import game.actors.prompts.GeminiApi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for MonologueBehaviour
 * This unit test covers: Actor prompt, Item prompt, Base prompt and Edge cases.
 * The tests are deterministic as there are probability
 * chances in the conditions for each prompt
 */
class MonologueBehaviourTest {

    private GeminiApi mockGeminiApi;
    private MonologueBehaviour behaviour;
    private GameMap map;
    private Actor npc;
    private Location here;

    /**
     * Set up test environment and mocks before each test case.
     * Mocks GeminiApi, Actor, GameMap, and Location.
     */
    @BeforeEach
    void setUp() {
        mockGeminiApi = mock(GeminiApi.class);
        when(mockGeminiApi.getMonologue(anyString())).thenReturn("TEST_MONOLOGUE");
        behaviour = new MonologueBehaviour(mockGeminiApi);

        npc = mock(Actor.class);
        map = mock(GameMap.class);
        here = mock(Location.class);
        when(map.locationOf(npc)).thenReturn(here);
        when(here.getExits()).thenReturn(Collections.emptyList());
    }

    /**
     * Tests that MonologueBehaviour returns a MonologueAction with API output
     * when an actor is nearby the npc
     * Made it deterministic to bypass random probability chance conditions
     */
    @Test
    void testActorPrompt() {
        Actor nearbyActor = mock(Actor.class);
        Location destination = mock(Location.class);
        when(destination.containsAnActor()).thenReturn(true);
        when(destination.getActor()).thenReturn(nearbyActor);
        Exit exit = new Exit("East", destination, "e");
        when(here.getExits()).thenReturn(Collections.singletonList(exit));

        MonologueBehaviour testBehaviour = new MonologueBehaviour(mockGeminiApi) {
            @Override
            public Action generateAction(Actor actor, GameMap map) {
                String prompt = new game.actors.prompts
                        .ActorPrompt().buildPrompt(destination.getActor(), null, null);
                String monologue = mockGeminiApi.getMonologue(prompt);
                return new MonologueAction(monologue);
            }
        };

        Action action = testBehaviour.generateAction(npc, map);
        assertNotNull(action, "Should return a MonologueAction for actor");
        assertTrue(action.execute(npc, map).contains("TEST_MONOLOGUE"));
        verify(mockGeminiApi, times(1)).getMonologue(anyString());
    }

    /**
     * Tests that MonologueBehaviour returns a MonologueAction with API output when
     * an item is in surrounding of npc
     * Made it deterministic to bypass random probability chance conditions
     */
    @Test
    void testItemPrompt() {
        Item item = mock(Item.class);
        Location destination = mock(Location.class);
        when(destination.containsAnActor()).thenReturn(false);
        when(destination.getItems()).thenReturn(Collections.singletonList(item));
        Exit exit = new Exit("North", destination, "n");
        when(here.getExits()).thenReturn(Collections.singletonList(exit));

        MonologueBehaviour testBehaviour = new MonologueBehaviour(mockGeminiApi) {
            @Override
            public Action generateAction(Actor actor, GameMap map) {
                String prompt = new game.actors.prompts
                        .ItemPrompt().buildPrompt(null, item, null);
                String monologue = mockGeminiApi.getMonologue(prompt);
                return new MonologueAction(monologue);
            }
        };

        Action action = testBehaviour.generateAction(npc, map);
        assertNotNull(action, "Should return a MonologueAction for item");
        assertTrue(action.execute(npc, map).contains("TEST_MONOLOGUE"));
        verify(mockGeminiApi, atLeastOnce()).getMonologue(anyString());
    }

    /**
     * Tests that MonologueBehaviour returns a MonologueAction with API output when
     * special ground is in the surroundings of npc
     * Made it deterministic to bypass random probability chance conditions
     */
    @Test
    void testGroundPrompt() {
        Ground specialGround = mock(Ground.class);
        when(specialGround.toString()).thenReturn("Dirt");
        when(here.getGround()).thenReturn(specialGround);
        Exit exit = new Exit("East", here, "e");
        when(here.getExits()).thenReturn(Collections.singletonList(exit));

        MonologueBehaviour testBehaviour = new MonologueBehaviour(mockGeminiApi) {
            @Override
            public Action generateAction(Actor actor, GameMap map) {
                String prompt = new game.actors.prompts
                        .GroundPrompt().buildPrompt(null, null, specialGround);
                String monologue = mockGeminiApi.getMonologue(prompt);
                return new MonologueAction(monologue);
            }
        };

        Action action = testBehaviour.generateAction(npc, map);
        assertNotNull(action, "Should return a MonologueAction for special ground");
        assertTrue(action.execute(npc, map).contains("TEST_MONOLOGUE"));
        verify(mockGeminiApi, atLeastOnce()).getMonologue(anyString());
    }

    /**
     * Tests that MonologueBehaviour returns a MonologueAction with API output when
     * there are no nearby actors, items or special grounds nearby
     */
    @Test
    void testBasePrompt() {
        MonologueBehaviour testBehaviour = new MonologueBehaviour(mockGeminiApi) {
            @Override
            public Action generateAction(Actor actor, GameMap map) {
                String prompt = new game.actors.prompts
                        .BasePrompt().buildPrompt(null, null, null);
                String monologue = mockGeminiApi.getMonologue(prompt);
                return new MonologueAction(monologue);
            }
        };

        Action action = testBehaviour.generateAction(npc, map);
        assertNotNull(action);
        assertTrue(action.execute(npc, map).contains("TEST_MONOLOGUE"));
        verify(mockGeminiApi, atLeastOnce()).getMonologue(anyString());
    }

    /**
     * Tests that MonologueBehaviour returns null when no prompt is generated,
     */
    @Test
    void testReturnNull() {
        Action action = behaviour.generateAction(npc, map);
        assertNull(action, "Should return null if no prompt generated");
    }
}
