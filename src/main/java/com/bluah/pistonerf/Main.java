package com.bluah.pistonerf;

import com.bluah.pistonerf.commands.PistonerfCommand;
import com.bluah.pistonerf.config.ConfigManager;
import com.bluah.pistonerf.listeners.*;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    private ConfigManager configManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        configManager = new ConfigManager();
        configManager.loadAllConfigs(getConfig());

        getCommand("pistonerf").setExecutor(new PistonerfCommand(this));


        getServer().getPluginManager().registerEvents(new PistonListener(this, configManager), this);
        getServer().getPluginManager().registerEvents(new DispenserListener(this, configManager), this);
        getServer().getPluginManager().registerEvents(new ObserverListener(this, configManager), this);
        getServer().getPluginManager().registerEvents(new VillagerListener(this, configManager), this);
        getServer().getPluginManager().registerEvents(new HarvestPreventionListener(this, configManager), this);

        getLogger().info("Pistonerf enabled with all features!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Pistonerf disabled!");
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
}