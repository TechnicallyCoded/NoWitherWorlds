package com.tcoded.nowitherworlds;

import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.world.ChunkLoadEvent;

public class MobFilterListener implements Listener {

    private final NoWitherWorlds plugin;
    private final PluginConfig config;

    public MobFilterListener(NoWitherWorlds plugin, PluginConfig config) {
        this.plugin = plugin;
        this.config = config;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onChunkLoad(ChunkLoadEvent event) {
        // Check if this world is in the filtered worlds list
        String worldName = event.getWorld().getName();
        if (!config.getFilteredWorlds().contains(worldName)) {
            return;
        }

        // Remove all banned mobs from the loaded chunk
        Entity[] entities = event.getChunk().getEntities();
        for (Entity entity : entities) {
            // Check if the entity type is banned
            if (!config.getBannedMobs().contains(entity.getType())) {
                continue;
            }

            // Schedule entity removal on the entity's region for Folia compatibility
            // This works on both Paper and Folia
            entity.getScheduler().run(plugin, (task) -> {
                if (!entity.isValid()) return;

                entity.remove();
                plugin.getLogger().info("Removed " + entity.getType() + " from chunk in world " + worldName + ". Location: " + entity.getLocation());
            }, null);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntitySpawn(EntitySpawnEvent event) {
        // Check if this world is in the filtered worlds list
        String worldName = event.getLocation().getWorld().getName();
        if (!config.getFilteredWorlds().contains(worldName)) {
            return;
        }

        // Check if the entity type is banned
        if (!config.getBannedMobs().contains(event.getEntityType())) {
            return;
        }

        event.setCancelled(true);
        plugin.getLogger().info("Prevented " + event.getEntityType() + " from spawning in world " + worldName + ". Location: " + event.getLocation());
    }
}
