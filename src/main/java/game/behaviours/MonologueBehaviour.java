package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.MonologueAction;
import game.actors.prompts.ActorPrompt;
import game.actors.prompts.BasePrompt;
import game.actors.prompts.GroundPrompt;
import game.actors.prompts.ItemPrompt;
import game.actors.prompts.GeminiApi;

import java.util.Random;

/**
 * Behaviour for generating monologue actions using an API.
 * Decides if NPC monologues about a nearby actor, item, ground, or nothing,
 * and generates String outputs using the Gemini API.
 * Each entity has its own set of predetermined conditions of whether it will
 * decide to monolgue about it.
 */
public class MonologueBehaviour implements Behaviour {
    private GeminiApi geminiApi;
    private final int HUNDRED_PERCENT = 100;
    private final int SNOW_PROMPT_CHANCE = 25;
    private final int FIRST_ITEM = 0;
    private final int ACTOR_PROMPT_CHANCE = 30;
    private final int ITEM_PROMPT_CHANCE = 35;
    private final int GROUND_PROMPT_CHANCE = 40;

    /**
     * Constructs a MonologueBehaviour using GeminiApi client in parameter
     *
     * @param geminiApi GeminiApi instance to use
     */
    public MonologueBehaviour(GeminiApi geminiApi) {
        this.geminiApi = geminiApi;
    }

    /**
     * Default constructor using geminiApi variable in class
     */
    public MonologueBehaviour() {
        this.geminiApi = new GeminiApi();
    }

    /**
     * Checks if the current ground is not snow.
     *
     * @param location location to check
     * @return true if the ground is not Snow else false
     */
    private boolean isSpecialGround(Location location) {
        String groundName = location.getGround().getClass().getSimpleName();
        return !groundName.equals("Snow");
    }

    /**
     * Generates a monologue action for an NPC, choosing actor, item, ground, or nothing
     * based on predetermined condiitons and if its in the surroundings
     *
     * @param actor NPC actor
     * @param map   game map
     * @return MonologueAction if monologue is generated, else null and wander around
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Random rand = new Random();
        Location here = map.locationOf(actor);
        Item item = null;
        Ground ground = null;
        String prompt = null;

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor() &&
                    rand.nextInt(HUNDRED_PERCENT) < ACTOR_PROMPT_CHANCE) {
                Actor otherActor = destination.getActor();
                prompt = new ActorPrompt().buildPrompt(otherActor, item, ground);
                break;
            } else if (!destination.getItems().isEmpty() &&
                    rand.nextInt(HUNDRED_PERCENT) < ITEM_PROMPT_CHANCE) {
                item = destination.getItems().get(FIRST_ITEM);
                prompt = new ItemPrompt().buildPrompt(actor, item, ground);
                break;
            } else if (isSpecialGround(here) &&
                    rand.nextInt(HUNDRED_PERCENT) < GROUND_PROMPT_CHANCE) {
                prompt = new GroundPrompt().buildPrompt(actor, item, here.getGround());
                break;
            }
        }
        if (prompt == null) {
            if (rand.nextInt(HUNDRED_PERCENT) < SNOW_PROMPT_CHANCE) {
                prompt = new BasePrompt().buildPrompt(actor, item, here.getGround());
            } else {
                return null;
            }
        }
        String monologue = geminiApi.getMonologue(prompt);
        return new MonologueAction(monologue);
    }
}

