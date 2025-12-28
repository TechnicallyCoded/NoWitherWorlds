package com.tcoded.nowitherworlds;

import org.bukkit.entity.EntityType;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PluginConfig {

    private final Set<String> filteredWorlds;
    private final Set<EntityType> bannedMobs;

    public static PluginConfig load(NoWitherWorlds plugin) {
        // Load worlds list
        List<String> worldsList = plugin.getConfig().getStringList("worlds");
        
        // Load banned mobs list
        List<String> mobsList = plugin.getConfig().getStringList("banned-mobs");
        
        // Create and return config object
        return new PluginConfig(worldsList, mobsList, plugin);
    }

    private PluginConfig(List<String> worldsList, List<String> mobsList, NoWitherWorlds plugin) {
        this.filteredWorlds = new HashSet<>(worldsList);
        
        this.bannedMobs = new HashSet<>();
        for (String mobName : mobsList) {
            try {
                EntityType entityType = EntityType.valueOf(mobName.toUpperCase());
                bannedMobs.add(entityType);
            } catch (IllegalArgumentException e) {
                plugin.getLogger().warning("Invalid entity type in config: " + mobName);
            }
        }

        // Validation
        if (filteredWorlds.isEmpty()) {
            plugin.getLogger().warning("No worlds configured for mob filtering!");
        }
        if (bannedMobs.isEmpty()) {
            plugin.getLogger().warning("No banned mobs configured!");
        }
    }

    public Set<String> getFilteredWorlds() {
        return filteredWorlds;
    }

    public Set<EntityType> getBannedMobs() {
        return bannedMobs;
    }
}
