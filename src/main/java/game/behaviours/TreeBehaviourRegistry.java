package game.behaviours;

//import game.grounds.DefaultTreeBehaviour;
import game.grounds.TreeBehaviour;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TreeBehaviourRegistry {
    private static Map<String, List<TreeBehaviour>> registry = new HashMap<>();

    public static String key(String mapName, Class<?> treeClass) {
        return mapName + ":" + treeClass.getSimpleName();
    }

    public static void register(String mapName, Class<?> treeClass, TreeBehaviour... behaviour) {
        registry.put(key(mapName, treeClass), Arrays.asList(behaviour));
    }

    public static List<TreeBehaviour> getBehaviour(String mapName, Class<?> treeClass) {
        return registry.get(key(mapName, treeClass));
    }
}
