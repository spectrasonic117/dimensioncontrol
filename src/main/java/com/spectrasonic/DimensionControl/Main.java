package com.spectrasonic.DimensionControl;

import com.spectrasonic.DimensionControl.listeners.PortalListener;
import com.spectrasonic.DimensionControl.listeners.managers.CommandManager;
import com.spectrasonic.DimensionControl.listeners.managers.ConfigManager;
import com.spectrasonic.DimensionControl.listeners.managers.ListenerManager;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Getter
    private ConfigManager configManager;
    @Getter
    private CommandManager commandManager;
    @Getter
    private ListenerManager listenerManager;

    @Override
    public void onEnable() {
        configManager = new ConfigManager(this);
        configManager.load();

        commandManager = new CommandManager(this);
        commandManager.register(configManager.getDimensionsConfig());

        listenerManager = new ListenerManager(this);
        listenerManager.register(new PortalListener(configManager.getDimensionsConfig()));

        getLogger().info("DimensionControl has been enabled!");
    }

    @Override
    public void onDisable() {
        configManager.save();
        getLogger().info("DimensionControl has been disabled!");
    }
}
