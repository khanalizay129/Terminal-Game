package game;

import edu.monash.fit2099.engine.displays.Display;

/**
 * Driver class for the game system.
 */
public class Application {

    /**
     * Main method to start the game.
     */
    public static void main(String[] args) {
        Display terminalDisplay = new Display();
        Earth earth = new Earth(terminalDisplay);

        try {
            for (String line : FancyMessage.GAME_TITLE.split("\n")) {
                new Display().println(line);
                try {
                    Thread.sleep(200);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            earth.constructWorld();

            earth.run();
        } catch (Exception e) {
            // General exception, to help debugging.
            e.printStackTrace();
        }
    }
}
