package game.actors;

import game.behaviours.MonologueBehaviour;
import game.behaviours.WanderBehaviour;

/**
 * Monologue NPC that can monologue using the Gemini API and wander around.
 */
public class MonologueNpc extends Npcs {

    /**
     * Constructs a monologue NPC
     * MonologueNPC starts with 1000 hitpoints and with MonologueBehaviour
     * and WanderBehaviour
     */
    public MonologueNpc() {
        super("Yapper", '6', 1000);
        addBehaviour(0, new MonologueBehaviour());
        addBehaviour(5, new WanderBehaviour());
    }
}
