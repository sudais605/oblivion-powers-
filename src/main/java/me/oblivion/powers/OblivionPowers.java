package me.oblivion.powers;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class OblivionPowers extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("Oblivion Powers has been enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("Oblivion Powers has been disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("oblivions")) {
            sender.sendMessage(ChatColor.AQUA + "========== Oblivion Powers ==========");
            sender.sendMessage(ChatColor.GRAY + "10 unique Oblivions are planned.");
            sender.sendMessage(ChatColor.YELLOW + "Information GUI is coming in a later build.");
            return true;
        }
        return false;
    }
}
