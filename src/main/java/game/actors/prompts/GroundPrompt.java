package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

public class GroundPrompt extends MonologuePrompt{
    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(ground.toString());
    }

    @Override
    public String promptMood() {
        return "Comfort, finally found peace after wandering in endless snow, you think you" +
                " found hope to finally end your endless nightmare of aimless wandering in" +
                " a game where there is no end, celebrate, elated, rejoice, but speak in" +
                "middle english like shakespeare and medival times with thou, thee etc";
    }
}
