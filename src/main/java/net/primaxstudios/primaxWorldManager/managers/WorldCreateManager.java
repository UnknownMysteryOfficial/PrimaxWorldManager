package net.primaxstudios.primaxWorldManager.managers;

import net.primaxstudios.primaxWorldManager.PrimaxWorldManager;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class WorldCreateManager {

    private final PrimaxWorldManager plugin;

    public WorldCreateManager(PrimaxWorldManager plugin) {
        this.plugin = plugin;
    }

    public void createWorld(String worldName, World.Environment environment){
        WorldCreator worldCreator = new WorldCreator(worldName);
        worldCreator.environment(environment);
        worldCreator.createWorld();
        saveWorldToConfig(worldName);
    }

    public void saveWorldToConfig(String worldName){
        File file = getFile();
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);

        List<String> worldNames = config.getStringList("worlds");
        if (!worldNames.contains(worldName)){
            worldNames.add(worldName);
            try {
                config.save(file);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }else{
            plugin.getLogger().info("Failed to save world " + worldName + " to config. World already exists.");
        }
    }

    private File getFile() {
        File file = new File(plugin.getDataFolder(), "worlds.yml");
        if (!file.exists()) {
            plugin.saveResource("worlds.yml", true);
        }
        return file;
    }
}
