package com.bluah.pistonerf.listeners;

import com.bluah.pistonerf.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;

import org.bukkit.block.data.type.Observer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockRedstoneEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ObserverListener implements Listener {
    private final ConfigManager configManager;
    private final JavaPlugin plugin;

    public ObserverListener(JavaPlugin plugin, ConfigManager configManager) {
        this.plugin = plugin;
        this.configManager = configManager;
    }

    @EventHandler
    public void onObserverUpdate(BlockRedstoneEvent event) {
        if (!configManager.isAntiObserverEnable()) return;

        Block block = event.getBlock();
        if (block.getType() == Material.OBSERVER) {
            Observer observer = (Observer) block.getBlockData();
            Block observedBlock = block.getRelative(observer.getFacing());

            if (configManager.getDisabledObserverBlocks().contains(observedBlock.getType())) {
                event.setNewCurrent(event.getOldCurrent());

                if (observer.isPowered()) {

                    Bukkit.getScheduler().runTaskLater(plugin, () -> {
                        observer.setPowered(false);
                        block.setBlockData(observer);
                    }, 1L);
                }

                plugin.getLogger().info("Prevented observer from triggering on disabled block: " + observedBlock.getType());
            }
        }
    }
}