package com.spectrasonic.DimensionControl.listeners.managers;

import com.spectrasonic.DimensionControl.listeners.PortalListener;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

@RequiredArgsConstructor
public class ListenerManager {

    private final JavaPlugin plugin;

    public void register(PortalListener portalListener) {
        PluginManager pluginManager = plugin.getServer().getPluginManager();
        pluginManager.registerEvents(portalListener, plugin);
    }
}
