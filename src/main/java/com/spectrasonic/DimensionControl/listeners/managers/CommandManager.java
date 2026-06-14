package com.spectrasonic.DimensionControl.listeners.managers;

import co.aikar.commands.PaperCommandManager;
import com.spectrasonic.DimensionControl.commands.EndCommand;
import com.spectrasonic.DimensionControl.commands.NetherCommand;
import com.spectrasonic.DimensionControl.config.DimensionsConfig;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.java.JavaPlugin;

@RequiredArgsConstructor
public class CommandManager {

    private final JavaPlugin plugin;
    @Getter
    private PaperCommandManager acfManager;

    public void register(DimensionsConfig dimensionsConfig) {
        acfManager = new PaperCommandManager(plugin);
        acfManager.registerCommand(new EndCommand(dimensionsConfig));
        acfManager.registerCommand(new NetherCommand(dimensionsConfig));
    }
}
