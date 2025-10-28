package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Abstract class for monologue prompts.
 * Handles all logic for building the prompt for all subclasses that extends this class
 * Enforces abstract methods for subclasses to generate prompt styles and moods
 * based on NPC surroundings.
 */
public abstract class MonologuePrompt {

    /**
     * Builds a short description of the NPC current surroundings.
     *
     * @param actor  actor involved in the prompt
     * @param item   item involved in the prompt
     * @param ground ground involved in the prompt
     * @return string describing the NPC mood and style based on focused entity
     */
    public abstract String promptStyle(Actor actor, Item item, Ground ground);

    /**
     * Describes current mood of the NPC for the prompt.
     *
     * @return string describing the NPC mood
     */
    public abstract String promptMood();

    /**
     * Builds the full prompt string for Gemini API
     * based on the NPC surrounding
     *
     * @param actor  mearby actor
     * @param item   nearby item
     * @param ground nearby ground
     * @return string to use for API prompt
     */
    public String buildPrompt(Actor actor, Item item, Ground ground) {
        return "You are a wandering NPC in a adventure style game with monsters and dragons, " +
                "every play turn you say a monologue about your surroundings and mood, " +
                "give a short sentence monologue about your surroundings, your surroundings is: "
                + promptStyle(actor, item, ground) + "your current mood is: " + promptMood();
    }

    /**
     * Helper function for building prompt based on surrounding focus object
     *
     * @param object focus object (actor/item/ground as string)
     * @return string to use in the prompt
     */
    protected String physicalObjectRetrieval(String object) {
        return "There is a " + object + " in your surrounding, " +
                "there may or may not be other things but your focus currently" +
                "is soley on " + object;
    }
}