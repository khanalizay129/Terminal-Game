package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Provides monologue prompt style and mood when an NPC is near a item.
 * Used to generate input for the Gemini API
 */
public class ItemPrompt extends MonologuePrompt {

    /**
     * Builds prompt style based on the item in the NPC surroundings.
     *
     * @param actor actor
     * @param item  nearby item triggering this prompt
     * @param ground ground
     * @return string describing the item
     */
    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(item.toString());
    }

    /**
     * Describes the mood for the item prompt
     *
     * @return string describing NPC mood when near an item
     */
    @Override
    public String promptMood() {
        return "Greedy, protective, treasure, " +
                "like gollum in hobbit with the ring calling it my precious";
    }
}
