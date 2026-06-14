package com.spectrasonic.DimensionControl.listeners;

import com.spectrasonic.DimensionControl.config.DimensionsConfig;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPortalEvent;

@RequiredArgsConstructor
public class PortalListener implements Listener {

    private final DimensionsConfig dimensionsConfig;

    @EventHandler
    public void onPlayerPortal(PlayerPortalEvent event) {
        Player player = event.getPlayer();
        World.Environment toEnvironment = event.getTo().getWorld().getEnvironment();

        boolean hasBypass = player.hasPermission("dimensioncontrol.bypass") ||
                player.isOp();

        if (toEnvironment == World.Environment.THE_END && dimensionsConfig.isClosed("end")) {
            if (!hasBypass && !player.hasPermission("dimensioncontrol.bypass.end")) {
                event.setCancelled(true);
                player.sendMessage("§cThe End is currently closed!");
            }
        } else if (toEnvironment == World.Environment.NETHER && dimensionsConfig.isClosed("nether")) {
            if (!hasBypass && !player.hasPermission("dimensioncontrol.bypass.nether")) {
                event.setCancelled(true);
                player.sendMessage("§cThe Nether is currently closed!");
            }
        }
    }
}
