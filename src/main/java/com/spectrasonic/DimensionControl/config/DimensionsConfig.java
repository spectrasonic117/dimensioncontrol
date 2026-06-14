package com.spectrasonic.DimensionControl.config;

import lombok.Getter;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashSet;
import java.util.Set;

public class DimensionsConfig {

    @Getter
    private final Set<String> closedDimensions = new HashSet<>();

    public void load(FileConfiguration config) {
        closedDimensions.clear();
        closedDimensions.addAll(config.getStringList("closed-dimensions"));
    }

    public void save(FileConfiguration config) {
        config.set("closed-dimensions", closedDimensions.stream().toList());
    }

    public void open(String dimension) {
        closedDimensions.remove(dimension);
    }

    public void close(String dimension) {
        closedDimensions.add(dimension);
    }

    public boolean isClosed(String dimension) {
        return closedDimensions.contains(dimension);
    }
}
