package com.bluah.pistonerf.commands;

import com.bluah.pistonerf.Main;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.List;

public class PistonerfCommand implements CommandExecutor, TabCompleter {
    private final Main plugin;

    public PistonerfCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("pistonerf")) return false;

        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            plugin.getConfigManager().loadAllConfigs(plugin.getConfig());
            sender.sendMessage(ChatColor.GREEN + "Pistonerf configuration reloaded.");
            return true;
        }

        sender.sendMessage(ChatColor.RED + "Usage: /pistonerf reload");
        return false;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            completions.add("reload");
        }
        return completions;
    }
}