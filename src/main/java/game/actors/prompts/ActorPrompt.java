package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Provides monologue prompt style and mood when an NPC is near a actor.
 * Used to generate input for the Gemini API
 */
public class ActorPrompt extends MonologuePrompt {

    /**
     * Builds prompt style based on the actor in the NPC surroundings.
     *
     * @param actor nearby actor triggering this prompt
     * @param item  item
     * @param ground ground
     * @return string describing the actor
     */
    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(actor.toString());
    }

    /**
     * Describes the mood for the actor prompt
     *
     * @return string describing NPC mood when near an actor
     */
    @Override
    public String promptMood() {
        return "Angry, hateful, you absolutely despise him";
    }
}
