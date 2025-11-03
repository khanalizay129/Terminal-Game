package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Bear;
import game.actors.Deer;
import game.actors.Player;
import game.actors.Wolf;
import game.grounds.DropFruitTreeBehaviour;
import game.behaviours.TreeBehaviourRegistry;
import game.grounds.*;
import game.actors.*;
import game.items.*;
import game.weapons.Axe;
import game.weapons.Bow;
import game.weapons.Torch;

import java.util.Arrays;
import java.util.List;

/**
 * Represents the Earth game world game.
 * It extends the World class and initializes the player, map, and starting actors.
 */
public class Earth extends World {

    /**
     * Constructor for the Earth world.
     *
     * @param display print messages to the console
     */
    public Earth(Display display) {
        super(display);
    }


    /**
     * Constructs the game map, registers ground types, adds trees and initial actors
     *
     * @throws Exception if map setup fails
     */
    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('T', WildAppleTree::new);
        groundCreator.registerGround('A', HazelnutTree::new);
        groundCreator.registerGround('Y', YewBerryTree::new);
        groundCreator.registerGround('#', Teledoor::new);
        groundCreator.registerGround('O', TeleportationCircle::new);
        groundCreator.registerGround(',', WildAppleSprout::new);
        groundCreator.registerGround('t', WildAppleSapling::new);
        groundCreator.registerGround('b', YewBerrySapling::new);
        groundCreator.registerGround('%', TeleportChest::new);
        groundCreator.registerGround('&', BuffDebuffChest::new);
        groundCreator.registerGround('$', WeaponChest::new);

        List<String> map = Arrays.asList(
                "..#....T................................",
                "....O...................................",
                "..Y...A.............t............b......",
                "........................................",
                "..............................,.........",
                "....b..........,........................",
                "..........................b.............",
                "........................................",
                "................b.......................",
                "........................................"
        );

        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        this.addGameMap(gameMap);


        List<String> planes = Arrays.asList(
                "....O.......,..",
                "...b.......%...",
                ".........#.....",
                "....b.......,..",
                ".b............."
        );
        GameMap planesMap = new GameMap("Planes", groundCreator, planes);
        this.addGameMap(planesMap);

        /**
         * Tree Behaviour Registration per GameMap
         */

        /**
         * Planes
         */
        TreeBehaviourRegistry.register("Planes", YewBerrySapling.class,
                                        new DropFruitTreeBehaviour(2, YewBerry::new),
                                        new GrowthTreeBehaviour(3, 50, YewBerryTree::new));

        TreeBehaviourRegistry.register("Planes", YewBerryTree.class,
                                        new DropFruitTreeBehaviour(5, YewBerry::new));

        TreeBehaviourRegistry.register("Planes", WildAppleSprout.class,
                                        new DropFruitTreeBehaviour(1, Apple::new),
                                        new GrowthTreeBehaviour(3, 100, WildAppleTree::new));

        TreeBehaviourRegistry.register("Planes", WildAppleTree.class,
                                        new DropFruitTreeBehaviour(3, Apple::new));

        TreeBehaviourRegistry.register("Planes", HazelnutTree.class,
                                        new DropFruitTreeBehaviour(10, Hazelnut::new));

        /**
         * Forest
         */
        TreeBehaviourRegistry.register("Forest", WildAppleSprout.class,
                                        new GrowthTreeBehaviour(3, 100, WildAppleSapling::new));

        TreeBehaviourRegistry.register("Forest", WildAppleSapling.class,
                                        new DropFruitTreeBehaviour(2, Apple::new),
                                        new GrowthTreeBehaviour(5, 100, WildAppleTree::new));

        TreeBehaviourRegistry.register("Forest", WildAppleTree.class,
                                        new DropFruitTreeBehaviour(3, null));

        TreeBehaviourRegistry.register("Forest", YewBerrySapling.class,
                                        new GrowthTreeBehaviour(3, 50, YewBerryTree::new));

        TreeBehaviourRegistry.register("Forest", YewBerryTree.class,
                                        new DropFruitTreeBehaviour(5, YewBerry::new));

        TreeBehaviourRegistry.register("Forest", HazelnutTree.class,
                                        new DropFruitTreeBehaviour(10, Hazelnut::new));

        TreeBehaviourRegistry.register("Forest", WolfYewBerryTree.class,
                new DropFruitTreeBehaviour(5, YewBerry::new),
                new DropFruitTreeBehaviour(true, YewBerry::new)
        );

        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(1, 1));
        //gameMap.at(1,3).addActor(new Deer());
        //gameMap.at(3,3).addActor(new Wolf());
        //gameMap.at(3, 1).addActor(new Bear());
        gameMap.at(10,5).setGround(new Tundra(List.of(Bear.class)));
        gameMap.at(10,9).setGround(new Caves(List.of(Bear.class, Wolf.class, Deer.class)));
        gameMap.at(7,5).setGround(new Meadows(List.of(Deer.class, Crocodile.class)));
        gameMap.at(24,6).setGround(new Swamp(List.of(Crocodile.class, Deer.class)));

        gameMap.at(2,3).setGround(new TeleportChest());
        gameMap.at(3,3).setGround(new BuffDebuffChest());
        gameMap.at(4,3).setGround(new WeaponChest());

        planesMap.at(2,4).setGround(new Tundra(List.of(Wolf.class, Crocodile.class)));
        planesMap.at(2,3).setGround(new Caves(List.of(Bear.class,Wolf.class)));
        planesMap.at(4,2).setGround(new Meadows(List.of(Deer.class,Bear.class)));
        planesMap.at(2,4).setGround(new Swamp(List.of(Crocodile.class)));

        planesMap.at(2,3).setGround(new TeleportChest());
        planesMap.at(3,3).setGround(new BuffDebuffChest());
        planesMap.at(4,3).setGround(new WeaponChest());

        gameMap.at(1,0).addItem(new Axe(15, "swings axe at", 75, "Axe", 'p'));
        gameMap.at(1,2).addItem(new Torch(10, "swings torch at", 50, "Torch", 'y'));
        gameMap.at(1,1).addItem(new Bow(5, "shoots arrow at", 25, "Bow", 'c'));

        Teledoor.addLocation(gameMap.at(10, 3));
        Teledoor.addLocation(planesMap.at(6, 1));

        TeleportationCircle.addLocation(gameMap.at(5, 7));
        TeleportationCircle.addLocation(planesMap.at(3, 4));

        TeleCube.addLocation(gameMap.at(5, 7));
        TeleCube.addLocation(planesMap.at(3, 4));

        gameMap.at(4, 7).addActor(new Dragon());
        gameMap.at(2, 3).addActor(new MonologueNpc());
    }
}
