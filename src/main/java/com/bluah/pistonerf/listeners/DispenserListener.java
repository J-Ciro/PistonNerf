package com.bluah.pistonerf.listeners;

import com.bluah.pistonerf.config.ConfigManager;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Dispenser;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.block.data.Directional;

public class DispenserListener implements Listener {
    private final ConfigManager configManager;
    private final JavaPlugin plugin;

    public DispenserListener(JavaPlugin plugin, ConfigManager configManager) {
        this.plugin = plugin;
        this.configManager = configManager;
    }

    @EventHandler
    public void onDispense(BlockDispenseEvent event) {
        if (!configManager.isAntiDispenserEnable()) return;

        Block block = event.getBlock();
        if (block.getState() instanceof Dispenser dispenser) {
            BlockFace facing = ((Directional) dispenser.getBlockData()).getFacing();
            Block affectedBlock = block.getRelative(facing);

            ItemStack dispensedItem = event.getItem();
            if (configManager.getDisabledDispenserItems().contains(dispensedItem.getType()) &&
                    configManager.getDisabledDispenserBlocks().contains(affectedBlock.getType())) {
                event.setCancelled(true);
                plugin.getLogger().info("Prevented dispenser interaction: " + dispensedItem.getType() + " on " + affectedBlock.getType());
            }
        }
    }
}