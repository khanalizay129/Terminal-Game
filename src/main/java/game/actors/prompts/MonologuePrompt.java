package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

public abstract class MonologuePrompt {
    public abstract String promptStyle(Actor actor, Item item, Ground ground);

    public abstract String promptMood();

    public String buildPrompt(Actor actor, Item item, Ground ground) {
        return "You are a wandering NPC in a adventure style game with monsters and dragons, " +
                "every play turn you say a monologue about your surroundings and mood, " +
                "give a short sentence monologue about your surroundings, your surroundings is: "
                + promptStyle(actor, item, ground) + "your current mood is: " + promptMood();
    }

    protected String physicalObjectRetrieval(String object) {
        return "There is a " + object + " in your surrounding, " +
                "there may or may not be other things but your focus currently" +
                "is soley on " + object;
    }
}