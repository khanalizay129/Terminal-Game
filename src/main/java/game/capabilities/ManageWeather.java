package game.capabilities;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.GroundCreator;
import game.weather.WeatherStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ManageWeather extends GameMap {

    private static final ArrayList<WeatherStatus> weather = new ArrayList<>();
    private WeatherStatus activeWeather = weather.get(0);


    /**
     * Constructor.
     *
     * @param name          Name of the map, e.g. Raya Lucaria
     * @param groundCreator Factory to create Ground objects
     * @param groundChar    Symbol that will represent empty Ground in this map
     * @param width         width of the GameMap, in characters
     * @param height        height of the GameMap, in characters
     */
    public ManageWeather(String name, GroundCreator groundCreator, char groundChar, int width, int height) throws GameEngineException {
        super(name, groundCreator, groundChar, width, height);
    }

    /**
     * Constructor that creates a map from a sequence of ASCII strings.
     *
     * @param name          Name of the map, e.g. Limgrave
     * @param groundCreator Factory to create Ground objects
     * @param lines         List of Strings representing rows of the map
     */
    public ManageWeather(String name, GroundCreator groundCreator, List<String> lines) throws GameEngineException {
        super(name, groundCreator, lines);
    }

    /**
     * Constructor that reads a map from file.
     *
     * @param name of the weather
     * @param groundCreator Factory to create Ground objects
     * @param mapFile       Name of a file containing an ASCII representation of a
     *                      level
     * @throws Exception when file I/O fails and unable to create grounds with
     *                   objects.
     */
    public ManageWeather(String name, GroundCreator groundCreator, String mapFile) throws Exception {
        super(name, groundCreator, mapFile);
    }


    public static void registerWeather(WeatherStatus weatherStatus) {
        weather.add(weatherStatus);
    }

    /**
     * random select a weather with a duration and intensity, let that weather occur until duration
     * ends then randomly select another one from registered weathers
     */
    public void tickWeatherStatus() {
        if (activeWeather.getDuration() == 0 | activeWeather == null){
            Random rand = new Random();
            activeWeather = weather.get(rand.nextInt(0, weather.toArray().length));
            activeWeather.setDuration(rand.nextInt(3, 5));
            activeWeather.setIntensity(rand.nextInt(1, 6));
        }
        else {
            activeWeather.setDuration(activeWeather.getDuration() - 1);
        }
    }


    @Override
    public void tick(){
        // tick activate weather
        tickWeatherStatus();
        System.out.println(super.toString() + " Weather report: " + activeWeather.toString());

        // Tick over all the items in inventories as well as the status effects held by the current actor.
        for (Actor actor : actorLocations) {
            if (this.contains(actor)) {
                for (Item item : new ArrayList<>(actor.getItemInventory())) { // Copy the list
                    item.tick(actorLocations.locationOf(actor), actor);
                    item.tickStatuses(actorLocations.locationOf(actor));
                }
                activeWeather.effect(actor);
            }
            actor.tickStatuses(actorLocations.locationOf(actor));
        }
        // tick ground and items on ground
        for (int y : heights) {
            for (int x : widths) {
                this.at(x, y).tick();
                // only effect grounds of certain type
                // Dirt, Snow, Fire
                activeWeather.effect(this.at(x, y));
            }
        }
    }
}
