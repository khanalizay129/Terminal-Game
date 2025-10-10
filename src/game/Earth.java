package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Bear;
import game.actors.Deer;
import game.actors.Player;
import game.actors.Wolf;
import game.grounds.*;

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


        List<String> map = Arrays.asList(
                ".......T................................",
                "........................................",
                "..Y...A.................................",
                "........................................",
                "........................................",
                ".....T..................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................"
        );

        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        this.addGameMap(gameMap);

        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(1, 1));
        //gameMap.at(1,3).addActor(new Deer());
        //gameMap.at(3,3).addActor(new Wolf());
        //gameMap.at(3, 1).addActor(new Bear());
        gameMap.at(10,5).setGround(new Tundra(List.of(Bear.class)));
        gameMap.at(10,9).setGround(new Caves(List.of(Bear.class, Wolf.class, Deer.class)));
        gameMap.at(7,5).setGround(new Meadows(List.of(Deer.class)));

    }
}
