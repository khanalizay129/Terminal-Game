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
import game.items.TeleCube;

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


        List<String> map = Arrays.asList(
                "...#...T................................",
                "........................................",
                "O.Y...A.................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................"
        );
        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        this.addGameMap(gameMap);


        List<String> planes = Arrays.asList(
                "....O..........",
                "...............",
                ".........#.....",
                "...............",
                "..............."
        );
        GameMap planesMap = new GameMap("Planes", groundCreator, planes);
        this.addGameMap(planesMap);



        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(1, 1));
        gameMap.at(1,3).addActor(new Deer());
        gameMap.at(3,3).addActor(new Wolf());
        gameMap.at(3, 1).addActor(new Bear());

        Teledoor.addLocation(gameMap.at(10, 3));
        Teledoor.addLocation(planesMap.at(6, 1));

        TeleportationCircle.addLocation(gameMap.at(5, 7));
        TeleportationCircle.addLocation(planesMap.at(3, 4));

        TeleCube.addLocation(gameMap.at(5, 7));
        TeleCube.addLocation(planesMap.at(3, 4));

    }
}
