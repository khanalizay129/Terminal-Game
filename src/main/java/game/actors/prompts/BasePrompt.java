package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

public class BasePrompt extends MonologuePrompt {

    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return "Nothing, you look around and theres nothing but snow around you" +
                "empty abyss, all you can see around you is snow nothing else";
    }

    @Override
    public String promptMood() {
        return " Sad, dark, empty, lost, tired, philosophical, deep, wise" +
                "endless wandering forever in a unknown land filled with snow";
    }
}
