package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

public class ItemPrompt extends MonologuePrompt {
    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(item.toString());
    }

    @Override
    public String promptMood() {
        return "Curious, greedy, protective, founders keepers, treasure, " +
                "like gollum in hobbit with the ring calling it my precious, " +
                "be obsessed, addicted to it, like you need it to survive and " +
                "without it you will die";
    }
}
