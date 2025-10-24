package com.bluah.pistonerf.listeners;

import com.bluah.pistonerf.config.ConfigManager;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class HarvestPreventionListener implements Listener {
    private final ConfigManager configManager;
    private final JavaPlugin plugin;

    public HarvestPreventionListener(JavaPlugin plugin, ConfigManager configManager) {
        this.plugin = plugin;
        this.configManager = configManager;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (!(event.getPlayer().getVehicle() != null)) return;

        Entity vehicle = event.getPlayer().getVehicle();
        Material blockType = event.getBlock().getType();

        if (isInMinecart(vehicle) && configManager.isPreventHarvestingFromMinecart() &&
                configManager.getDisabledCropsFromMinecart().contains(blockType)) {
            event.setCancelled(true);
            plugin.getLogger().info("Prevented harvesting from minecart: " + blockType);
        } else if (isInSaddledMob(vehicle) && configManager.isPreventHarvestingFromSaddle() &&
                configManager.getDisabledCropsFromSaddle().contains(blockType)) {
            event.setCancelled(true);
            plugin.getLogger().info("Prevented harvesting from saddle: " + blockType);
        } else if (isInBoat(vehicle) && configManager.isPreventHarvestingFromBoat() &&
                configManager.getDisabledCropsFromBoat().contains(blockType)) {
            event.setCancelled(true);
            plugin.getLogger().info("Prevented harvesting from boat: " + blockType);
        }
    }

    private boolean isInMinecart(Entity vehicle) {
        return vehicle instanceof Minecart;
    }

    private boolean isInSaddledMob(Entity vehicle) {
        return vehicle instanceof AbstractHorse || vehicle instanceof Pig || vehicle instanceof Strider;
    }

    private boolean isInBoat(Entity vehicle) {
        return vehicle instanceof Boat;
    }
}