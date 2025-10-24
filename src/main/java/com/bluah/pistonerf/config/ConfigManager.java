package com.bluah.pistonerf.config;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import java.util.*;
import java.util.stream.Collectors;

public class ConfigManager {
    // Booleans existentes + nuevos
    private boolean disablePistonByBlock;
    private boolean disableSlimeHoneyInteractionByBlock;
    private boolean breakPistonOnDisable;
    private boolean dropPistonOnBreak;
    private boolean allowMinecartInteractions;
    private boolean antiDispenserEnable;
    private boolean antiObserverEnable;
    private boolean preventVillagerHarvesting;
    private boolean preventHarvestingFromMinecart;
    private boolean preventHarvestingFromSaddle;
    private boolean preventHarvestingFromBoat;

    // Sets existentes + nuevos para crops
    private final Set<Material> disabledBlocks = new HashSet<>();
    private final Set<Material> disabledSlimeHoneyInteractions = new HashSet<>();
    private final Set<Material> disabledDispenserItems = new HashSet<>();
    private final Set<Material> disabledDispenserBlocks = new HashSet<>();
    private final Set<Material> disabledObserverBlocks = new HashSet<>();
    private final Set<Material> disabledCropsFromMinecart = new HashSet<>();
    private final Set<Material> disabledCropsFromSaddle = new HashSet<>();
    private final Set<Material> disabledCropsFromBoat = new HashSet<>();

    public void loadAllConfigs(ConfigurationSection config) {
        loadBooleanConfigs(config);
        loadMaterialConfigs(config);
    }

    private void loadBooleanConfigs(ConfigurationSection config) {
        disablePistonByBlock = config.getBoolean(IConfigKeys.DISABLE_PISTON_BY_BLOCK);
        disableSlimeHoneyInteractionByBlock = config.getBoolean(IConfigKeys.DISABLE_SLIME_HONEY_INTERACTION_BY_BLOCK);
        breakPistonOnDisable = config.getBoolean(IConfigKeys.BREAK_PISTON_ON_DISABLE);
        dropPistonOnBreak = config.getBoolean(IConfigKeys.DROP_PISTON_ON_BREAK);
        allowMinecartInteractions = config.getBoolean(IConfigKeys.ALLOW_MINECART_INTERACTIONS);
        antiDispenserEnable = config.getBoolean(IConfigKeys.ANTI_DISPENSER_ENABLE);
        antiObserverEnable = config.getBoolean(IConfigKeys.ANTI_OBSERVER_ENABLE);
        preventVillagerHarvesting = config.getBoolean(IConfigKeys.PREVENT_VILLAGER_HARVESTING);
        // Nuevos booleans
        preventHarvestingFromMinecart = config.getBoolean(IConfigKeys.PREVENT_HARVESTING_FROM_MINECART);
        preventHarvestingFromSaddle = config.getBoolean(IConfigKeys.PREVENT_HARVESTING_FROM_SADDLE);
        preventHarvestingFromBoat = config.getBoolean(IConfigKeys.PREVENT_HARVESTING_FROM_BOAT);
    }

    private void loadMaterialConfigs(ConfigurationSection config) {
        // Clear all
        disabledBlocks.clear();
        disabledSlimeHoneyInteractions.clear();
        disabledDispenserItems.clear();
        disabledDispenserBlocks.clear();
        disabledObserverBlocks.clear();
        disabledCropsFromMinecart.clear();
        disabledCropsFromSaddle.clear();
        disabledCropsFromBoat.clear();

        // Load condicionales
        if (disablePistonByBlock) disabledBlocks.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_BLOCKS));
        if (disableSlimeHoneyInteractionByBlock) disabledSlimeHoneyInteractions.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_SLIME_HONEY_INTERACTIONS));
        if (antiDispenserEnable) {
            disabledDispenserItems.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_DISPENSER_ITEMS));
            disabledDispenserBlocks.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_DISPENSER_BLOCKS));
        }
        if (antiObserverEnable) disabledObserverBlocks.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_OBSERVER_BLOCKS));
        // Nuevos loads (siempre, ya que booleans controlan uso)
        disabledCropsFromMinecart.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_CROPS_FROM_MINECART));
        disabledCropsFromSaddle.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_CROPS_FROM_SADDLE));
        disabledCropsFromBoat.addAll(loadMaterialsFromList(config, IConfigKeys.DISABLED_CROPS_FROM_BOAT));
    }

    private Set<Material> loadMaterialsFromList(ConfigurationSection config, String key) {
        return config.getStringList(key).stream()
                .map(Material::matchMaterial)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }

    // Getters existentes + nuevos
    public boolean isDisablePistonByBlock() { return disablePistonByBlock; }
    public Set<Material> getDisabledBlocks() { return Collections.unmodifiableSet(disabledBlocks); }
    public boolean isDisableSlimeHoneyInteractionByBlock() { return disableSlimeHoneyInteractionByBlock; }
    public Set<Material> getDisabledSlimeHoneyInteractions() { return Collections.unmodifiableSet(disabledSlimeHoneyInteractions); }
    public boolean isBreakPistonOnDisable() { return breakPistonOnDisable; }
    public boolean isDropPistonOnBreak() { return dropPistonOnBreak; }
    public boolean isAllowMinecartInteractions() { return allowMinecartInteractions; }
    public boolean isAntiDispenserEnable() { return antiDispenserEnable; }
    public Set<Material> getDisabledDispenserItems() { return Collections.unmodifiableSet(disabledDispenserItems); }
    public Set<Material> getDisabledDispenserBlocks() { return Collections.unmodifiableSet(disabledDispenserBlocks); }
    public boolean isAntiObserverEnable() { return antiObserverEnable; }
    public Set<Material> getDisabledObserverBlocks() { return Collections.unmodifiableSet(disabledObserverBlocks); }
    public boolean isPreventVillagerHarvesting() { return preventVillagerHarvesting; }
    // Nuevos getters
    public boolean isPreventHarvestingFromMinecart() { return preventHarvestingFromMinecart; }
    public Set<Material> getDisabledCropsFromMinecart() { return Collections.unmodifiableSet(disabledCropsFromMinecart); }
    public boolean isPreventHarvestingFromSaddle() { return preventHarvestingFromSaddle; }
    public Set<Material> getDisabledCropsFromSaddle() { return Collections.unmodifiableSet(disabledCropsFromSaddle); }
    public boolean isPreventHarvestingFromBoat() { return preventHarvestingFromBoat; }
    public Set<Material> getDisabledCropsFromBoat() { return Collections.unmodifiableSet(disabledCropsFromBoat); }
}