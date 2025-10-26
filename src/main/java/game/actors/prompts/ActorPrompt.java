package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

public class ActorPrompt extends MonologuePrompt {

    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(actor.toString());
    }

    @Override
    public String promptMood() {
        return "Funny, comedian, make fun of him, ragebait him, keep disturbing him," +
                "try to disturb him and annoy him to the point he wants to chase you" +
                "and kill you, be the most annoying npc that " +
                " he need kill you just to stop your yapping as you have the most health" +
                "in the game and is basically unstoppable and unkillable";
    }
}
