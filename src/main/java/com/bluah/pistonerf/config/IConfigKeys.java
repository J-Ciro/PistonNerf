package com.bluah.pistonerf.config;

public interface IConfigKeys {
    // Pistons
    String DISABLE_PISTON_BY_BLOCK = "disable_piston_by_block";
    String DISABLED_BLOCKS = "disabled_blocks";
    String BREAK_PISTON_ON_DISABLE = "break_piston_on_disable";
    String DROP_PISTON_ON_BREAK = "drop_piston_on_break";

    // Slime/Honey
    String DISABLE_SLIME_HONEY_INTERACTION_BY_BLOCK = "disable_slime_honey_interaction_by_block";
    String DISABLED_SLIME_HONEY_INTERACTIONS = "disabled_slime_honey_interactions";
    String ALLOW_MINECART_INTERACTIONS = "allow_minecart_interactions";

    // Dispenser
    String ANTI_DISPENSER_ENABLE = "anti-dispenser-enable";
    String DISABLED_DISPENSER_ITEMS = "disabled-dispenser-items";
    String DISABLED_DISPENSER_BLOCKS = "disabled-dispenser-blocks";

    // Observer
    String ANTI_OBSERVER_ENABLE = "anti-observer-enable";
    String DISABLED_OBSERVER_BLOCKS = "disabled-observer-blocks";

    // Villager
    String PREVENT_VILLAGER_HARVESTING = "prevent-villager-harvesting";

    // Harvest Prevention
    String PREVENT_HARVESTING_FROM_MINECART = "prevent-harvesting-from-minecart";
    String DISABLED_CROPS_FROM_MINECART = "disabled-crops-from-minecart";
    String PREVENT_HARVESTING_FROM_SADDLE = "prevent-harvesting-from-saddle";
    String DISABLED_CROPS_FROM_SADDLE = "disabled-crops-from-saddle";
    String PREVENT_HARVESTING_FROM_BOAT = "prevent-harvesting-from-boat";
    String DISABLED_CROPS_FROM_BOAT = "disabled-crops-from-boat";
}