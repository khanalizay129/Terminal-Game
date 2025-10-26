package game.actors;

import game.behaviours.MonologueBehaviour;
import game.behaviours.WanderBehaviour;

public class MonologueNpc extends Npcs {

    public MonologueNpc() {
        super("Yapper", '6', 1000);
        addBehaviour(0, new MonologueBehaviour());
        addBehaviour(5, new WanderBehaviour());
    }
}
