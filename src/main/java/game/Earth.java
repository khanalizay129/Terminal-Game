package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Bear;
import game.actors.Deer;
import game.actors.Player;
import game.actors.Wolf;
import game.capabilities.ManageWeather;
import game.grounds.DropFruitTreeBehaviour;
import game.behaviours.TreeBehaviourRegistry;
import game.grounds.*;
import game.actors.*;
import game.items.*;
import game.weapons.Axe;
import game.weapons.Bow;
import game.weapons.Torch;
import game.capabilities.ManageWeather;
import game.grounds.DropFruitTreeBehaviour;
import game.behaviours.TreeBehaviourRegistry;
import game.weather.Blizzard;
import game.weather.Rain;
import game.weather.Sunny;
import game.weather.ThunderStorm;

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
        groundCreator.registerGround('$', WeaponChest::new);
        groundCreator.registerGround('&', BuffDebuffChest::new);

        ManageWeather.registerWeather(new Sunny());
        ManageWeather.registerWeather(new Blizzard());
        ManageWeather.registerWeather(new Rain());
        ManageWeather.registerWeather(new ThunderStorm());
        groundCreator.registerGround('&', BuffDebuffChest::new);
        groundCreator.registerGround('$', WeaponChest::new);



        List<String> mapForest = Arrays.asList(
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

        ManageWeather forest = new ManageWeather("Forest", groundCreator, mapForest);
        this.addGameMap(forest);


        List<String> mapPlanes = Arrays.asList(
                "....O.......,..",
                "...b.......%...",
                ".........#.....",
                "....b.......,..",
                ".b............."
        );
        ManageWeather planes = new ManageWeather("Planes", groundCreator, mapPlanes);
        this.addGameMap(planes);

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
        this.addPlayer(player, forest.at(1, 1));

        forest.at(2,2).setGround(new TeleportChest());
        forest.at(2,4).setGround(new WeaponChest());
        forest.at(3,3).setGround(new BuffDebuffChest());
        forest.at(10,5).setGround(new Tundra(List.of(Bear.class)));
        forest.at(10,9).setGround(new Caves(List.of(Bear.class, Wolf.class, Deer.class)));
        forest.at(7,5).setGround(new Meadows(List.of(Deer.class, Crocodile.class)));
        forest.at(24,6).setGround(new Swamp(List.of(Crocodile.class, Deer.class)));
        gameMap.at(2,3).setGround(new TeleportChest());
        gameMap.at(3,3).setGround(new BuffDebuffChest());
        gameMap.at(4,3).setGround(new WeaponChest());

        planes.at(2,3).setGround(new Caves(List.of(Bear.class,Wolf.class)));
        planes.at(4,2).setGround(new Meadows(List.of(Deer.class,Bear.class)));
        planes.at(2,4).setGround(new Tundra(List.of(Wolf.class, Crocodile.class)));
        planes.at(2,4).setGround(new Swamp(List.of(Crocodile.class)));
        planes.at(2,3).setGround(new TeleportChest());

        forest.at(1,0).addItem(new Axe(15, "swings axe at", 75, "Axe", 'p'));
        forest.at(1,2).addItem(new Torch(10, "swings torch at", 50, "Torch", 'y'));
        forest.at(1,1).addItem(new Bow(5, "shoots arrow at", 25, "Bow", 'c'));
        planesMap.at(2,3).setGround(new TeleportChest());
        planesMap.at(3,3).setGround(new BuffDebuffChest());
        planesMap.at(4,3).setGround(new WeaponChest());

        Teledoor.addLocation(forest.at(10, 3));
        Teledoor.addLocation(planes.at(6, 1));

        TeleportationCircle.addLocation(forest.at(5, 7));
        TeleportationCircle.addLocation(planes.at(3, 4));

        TeleCube.addLocation(forest.at(5, 7));
        TeleCube.addLocation(planes.at(3, 4));

        forest.at(4, 7).addActor(new Dragon());
        forest.at(2, 3).addActor(new MonologueNpc());
    }
}
