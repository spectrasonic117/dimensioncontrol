package com.spectrasonic.DimensionControl.listeners.managers;

import com.spectrasonic.DimensionControl.config.DimensionsConfig;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.java.JavaPlugin;

@RequiredArgsConstructor
@Getter
public class ConfigManager {

    private final JavaPlugin plugin;
    private final DimensionsConfig dimensionsConfig = new DimensionsConfig();

    public void load() {
        plugin.getConfig().options().copyDefaults(true);
        plugin.saveDefaultConfig();
        dimensionsConfig.load(plugin.getConfig());
    }

    public void save() {
        dimensionsConfig.save(plugin.getConfig());
        plugin.saveConfig();
    }
}
