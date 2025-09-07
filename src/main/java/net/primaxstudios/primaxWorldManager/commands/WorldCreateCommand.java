package net.primaxstudios.primaxWorldManager.commands;

import net.primaxstudios.primaxWorldManager.PrimaxWorldManager;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class WorldCreateCommand implements TabExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        Player player = (Player) sender;

        if (args.length == 3){

            /*
            Command ran: /pwm create <world name> <environment>
            args[0] = create
            args[1] = world name
            args[2] = environment
             */

            String worldName = args[1];
            World.Environment worldEnvironment = World.Environment.valueOf(args[2]);

            PrimaxWorldManager.getWorldCreateManager().createWorld(worldName, worldEnvironment);

        } else {
            PrimaxWorldManager.getColoredMessage().sendColorMessage(player, "Correct usage is: /pwm create <world name> <environment> <generator>");
        }

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (args.length == 1){
            return Arrays.asList("create", "import", "unload");
        }else if (args.length == 2){
            return Arrays.asList("NORMAL", "NETHER", "THE_END");
        } else if (args.length == 3) {
           return Collections.singletonList("<generator>");
        }
        return List.of();
    }
}
