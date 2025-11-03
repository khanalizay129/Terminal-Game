package game.grounds;

import edu.monash.fit2099.demo.conwayslife.Status;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FrostbiteStatus;
import game.capabilities.PoisonStatus;
import game.effects.ActorEffect;
import game.effects.FrostbiteEffect;
import game.effects.HealEffect;
import game.effects.PoisonEffect;

import javax.security.auth.Destroyable;
import java.util.*;

/**
 * Buffs/Debuffs player when they destroy the chest
 */
public class BuffDebuffChest extends Chest {
    private final List<ActorEffect> effects = new ArrayList<>();

    /**
     * Constructor.
     */
    public BuffDebuffChest() {
        super('&', "Buff/Debuff Chest");

        effects.add(new PoisonEffect());
        effects.add(new FrostbiteEffect());
        effects.add(new HealEffect());
    }

    /**
     * Implemented by subclasses of chest, decides on what action to carry out
     * @param actor player
     * @param map location of chest
     */
    @Override
    public String destroyBy(Actor actor, GameMap map) {
        Random random = new Random();
        Location location = map.locationOf(actor);

        ActorEffect effect = effects.get(random.nextInt(effects.size()));
        effect.ActorEffect(actor, location);
        location.setGround(new Dirt());

        return actor + " has destroyed " + this + ".\n" +
                actor + " has been given the " + effect;

    }
}
