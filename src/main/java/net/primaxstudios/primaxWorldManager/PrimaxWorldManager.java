package net.primaxstudios.primaxWorldManager;

import net.primaxstudios.primaxWorldManager.managers.WorldCreateManager;
import net.primaxstudios.primaxWorldManager.utils.ColoredMessage;
import org.bukkit.plugin.java.JavaPlugin;

public final class PrimaxWorldManager extends JavaPlugin {

    public static WorldCreateManager worldCreateManager;
    public static ColoredMessage coloredMessage;

    @Override
    public void onEnable() {
        // Plugin startup logic
        worldCreateManager = new WorldCreateManager(this);
        coloredMessage = new ColoredMessage();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static WorldCreateManager getWorldCreateManager(){
        return worldCreateManager;
    }

    public static ColoredMessage getColoredMessage(){
        return coloredMessage;
    }
}
