package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Provides monologue prompt style and mood when an NPC is near nothing.
 * Used to generate input for the Gemini API
 */
public class BasePrompt extends MonologuePrompt {

    /**
     * Builds prompt style based on the snow ground in the NPC surroundings.
     *
     * @param actor actor
     * @param item  item
     * @param ground ground
     * @return string describing the snow ground
     */
    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return "Nothing, you look around and theres nothing but snow around you";
    }

    /**
     * Describes the mood for the base prompt
     *
     * @return string describing NPC mood when near nothing
     */
    @Override
    public String promptMood() {
        return " Sad, empty, lost, tired, philosophical";
    }
}
