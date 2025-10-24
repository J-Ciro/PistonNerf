package com.bluah.pistonerf.listeners;

import com.bluah.pistonerf.config.ConfigManager;
import org.bukkit.block.data.Ageable;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class VillagerListener implements Listener {
    private final ConfigManager configManager;
    private final JavaPlugin plugin;

    public VillagerListener(JavaPlugin plugin, ConfigManager configManager) {
        this.plugin = plugin;
        this.configManager = configManager;
    }

    @EventHandler
    public void onVillagerHarvest(EntityChangeBlockEvent event) {
        if (!(event.getEntity() instanceof Villager)) return;

        if (event.getBlock().getBlockData() instanceof Ageable ageable) {
            if (ageable.getAge() == ageable.getMaximumAge() && configManager.isPreventVillagerHarvesting()) {
                event.setCancelled(true);
                plugin.getLogger().info("Prevented villager from harvesting mature crop: " + event.getBlock().getType());
            }
        }
    }
}