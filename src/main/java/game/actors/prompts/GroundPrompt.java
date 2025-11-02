package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Provides monologue prompt style and mood when an NPC is near a ground object.
 * Used to generate input for the Gemini API
 */
public class GroundPrompt extends MonologuePrompt {

    /**
     * Builds prompt style based on the actor in the NPC surroundings.
     *
     * @param actor actor
     * @param item  item
     * @param ground nearby ground triggering this prompt
     * @return string describing the ground
     */
    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(ground.toString());
    }

    /**
     * Describes the mood for the ground prompt
     *
     * @return string describing NPC mood when near a ground
     */
    @Override
    public String promptMood() {
        return "Celebrate, rejoice, but speak in" +
                "middle english like shakespeare and medival with thou, thee etc";
    }
}
