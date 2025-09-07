package net.primaxstudios.primaxWorldManager.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;

public class ColoredMessage {

    public void sendColorMessage(Player player, String message){
        Component componentMessage = LegacyComponentSerializer.legacyAmpersand().deserialize(message);
        player.sendMessage(componentMessage);
    }
}
