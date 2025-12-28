package com.tcoded.nowitherworlds;

import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public final class NoWitherWorlds extends JavaPlugin {

    private PluginConfig config;

    @Override
    public void onEnable() {
        // Save default config if it doesn't exist
        saveDefaultConfig();

        // Load configuration
        config = PluginConfig.load(this);

        // Register event listener
        getServer().getPluginManager().registerEvents(
                new MobFilterListener(this, config),
                this
        );

        getLogger().info("Filtered worlds: " + config.getFilteredWorlds());
        getLogger().info("Banned mobs: " + config.getBannedMobs());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        HandlerList.unregisterAll(this);
    }
}
