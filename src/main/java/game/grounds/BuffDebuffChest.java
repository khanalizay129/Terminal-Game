package game.grounds;

import edu.monash.fit2099.demo.conwayslife.Status;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FrostbiteStatus;
import game.capabilities.PoisonStatus;
import game.effects.ActorEffect;
import game.effects.FrostbiteEffect;
import game.effects.HealEffect;
import game.effects.PoisonEffect;

import java.util.*;

/**
 * Buffs/Debuffs player when they destroy the chest
 */
public class BuffDebuffChest extends Chest{
    private final List<ActorEffect> effects = new ArrayList<>();

    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param name        of ground type
     */
    public BuffDebuffChest(char displayChar, String name) {
        super(displayChar, name);

        effects.add(new PoisonEffect());
        effects.add(new FrostbiteEffect());
        effects.add(new HealEffect());
    }

    /**
     * Implemented by subclasses of chest, decides on what action to carry out
     * @param actor player
     * @param location location of chest
     */
    @Override
    protected void chestEffect(Actor actor, Location location) {
        Random random = new Random();

        ActorEffect effect = effects.get(random.nextInt(effects.size()));
        effect.ActorEffect(actor, location);

    }
}
