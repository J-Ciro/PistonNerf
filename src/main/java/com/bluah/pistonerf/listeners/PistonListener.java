package com.bluah.pistonerf.listeners;

import com.bluah.pistonerf.config.ConfigManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Minecart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PistonListener implements Listener {
    private final ConfigManager configManager;
    private final JavaPlugin plugin;

    public PistonListener(JavaPlugin plugin, ConfigManager configManager) {
        this.plugin = plugin;
        this.configManager = configManager;
    }

    @EventHandler
    public void onPistonExtend(BlockPistonExtendEvent event) {
        handlePistonMovement(event.getBlocks(), event.getBlock(), event);
    }

    @EventHandler
    public void onPistonRetract(BlockPistonRetractEvent event) {
        handlePistonMovement(event.getBlocks(), event.getBlock(), event);
    }

    private void handlePistonMovement(List<org.bukkit.block.Block> blocks, org.bukkit.block.Block piston, Object event) {
        if (blocks.isEmpty()) return;

        List<Material> movingMaterials = blocks.stream().map(org.bukkit.block.Block::getType).collect(Collectors.toList());
        boolean containsSlimeOrHoney = movingMaterials.contains(Material.SLIME_BLOCK) || movingMaterials.contains(Material.HONEY_BLOCK);
        boolean allowMinecartInteractions = configManager.isAllowMinecartInteractions();

        boolean shouldCancel = false;
        if (!allowMinecartInteractions || !containsSlimeOrHoney) {
            // Lógica normal para pistons o slime/honey
            if ((containsSlimeOrHoney && configManager.isDisableSlimeHoneyInteractionByBlock() &&
                    movingMaterials.stream().anyMatch(configManager.getDisabledSlimeHoneyInteractions()::contains)) ||
                    (!containsSlimeOrHoney && configManager.isDisablePistonByBlock() &&
                            movingMaterials.stream().anyMatch(configManager.getDisabledBlocks()::contains))) {
                shouldCancel = true;
            }
        } else {
            // Minecart bypass
            boolean minecartNearby = checkForMinecartNearby(piston.getLocation());
            if (!minecartNearby && movingMaterials.stream().anyMatch(configManager.getDisabledSlimeHoneyInteractions()::contains)) {
                shouldCancel = true;
            }
        }

        if (shouldCancel) {
            setEventCancelled(event);
            handlePistonBreaking(piston);
            plugin.getLogger().info("Prevented piston movement for blocks: " + movingMaterials);
        }
    }

    private boolean checkForMinecartNearby(Location location) {
        double radius = 2.0;
        return Objects.requireNonNull(location.getWorld()).getNearbyEntities(location, radius, radius, radius).stream()
                .anyMatch(e -> e instanceof Minecart);
    }

    private void setEventCancelled(Object event) {
        if (event instanceof BlockPistonExtendEvent) {
            ((BlockPistonExtendEvent) event).setCancelled(true);
        } else if (event instanceof BlockPistonRetractEvent) {
            ((BlockPistonRetractEvent) event).setCancelled(true);
        }
    }

    private void handlePistonBreaking(org.bukkit.block.Block piston) {
        if (configManager.isBreakPistonOnDisable()) {
            Material pistonMaterial = piston.getType();
            piston.setType(Material.AIR);
            if (configManager.isDropPistonOnBreak()) {
                piston.getWorld().dropItemNaturally(piston.getLocation(), new org.bukkit.inventory.ItemStack(pistonMaterial, 1));
            }
        }
    }
}