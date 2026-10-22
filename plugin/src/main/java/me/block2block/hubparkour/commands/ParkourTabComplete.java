package me.block2block.hubparkour.commands;


import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@SuppressWarnings("unused")
public class ParkourTabComplete implements TabCompleter {

    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] args) {
        if (command.getName().equals("parkour")) {
            if (args.length == 1) {
                List<String> subcommands = Arrays.asList("checkpoint", "reset", "leaderboard", "leave", "setup", "delete", "list", "hologram", "reload", "done", "cancel", "input", "teleport", "edit", "removetime", "cleartimes", "resetalltimes", "resettimes", "stats", "import", "gui", "forcecancel");
                return getSubcommands(args, subcommands);
            } else {
                if (args[0].equalsIgnoreCase("hologram")) {
                    if (args.length == 2) {
                        List<String> subcommands = Arrays.asList("list", "delete", "create");
                        return getSubcommands(args, subcommands);
                    }
                    return new ArrayList<>();
                } else if (args[0].equalsIgnoreCase("forcecancel")) {
                    if (args.length == 2) {
                        List<String> names = new ArrayList<>();
                        for (Player player : Bukkit.getOnlinePlayers()) {
                            names.add(player.getName());
                        }
                        return getSubcommands(args, names);
                    } else if (args.length == 3) {
                        return getSubcommands(args, Arrays.asList("now", "defer", "-s"));
                    } else if (args.length == 4) {
                        return getSubcommands(args, args[2].equalsIgnoreCase("-s") ? Arrays.asList("now", "defer") : Collections.singletonList("-s"));
                    }
                }
            }
        }
        return null;
    }

    private List<String> getSubcommands(String[] args, List<String> subcommands) {
        List<String> list = new ArrayList<>();

        for (String subcommand : subcommands) {
            if (subcommand.toLowerCase().startsWith(args[args.length - 1].toLowerCase())) {
                list.add(subcommand);
            }
        }

        Collections.sort(list);
        return list;
    }
}
