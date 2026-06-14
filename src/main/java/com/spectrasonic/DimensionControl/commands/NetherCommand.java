package com.spectrasonic.DimensionControl.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.*;
import com.spectrasonic.DimensionControl.config.DimensionsConfig;
import lombok.RequiredArgsConstructor;
import org.bukkit.command.CommandSender;

@RequiredArgsConstructor
@CommandAlias("nether")
@CommandPermission("dimensioncontrol.nether")
@Description("Manage the Nether dimension")
public class NetherCommand extends BaseCommand {

    private final DimensionsConfig dimensionsConfig;

    @Default
    public void onDefault(CommandSender sender) {
        sender.sendMessage("§eUsage: /nether <open|close|status>");
    }

    @Subcommand("open")
    @Description("Open the Nether dimension")
    public void onOpen(CommandSender sender) {
        dimensionsConfig.open("nether");
        sender.sendMessage("§aThe nether has been opened!");
    }

    @Subcommand("close")
    @Description("Close the Nether dimension")
    public void onClose(CommandSender sender) {
        dimensionsConfig.close("nether");
        sender.sendMessage("§aThe nether has been closed!");
    }

    @Subcommand("status")
    @Description("Check the Nether dimension status")
    public void onStatus(CommandSender sender) {
        boolean isClosed = dimensionsConfig.isClosed("nether");
        sender.sendMessage("§eThe nether is currently " + (isClosed ? "§cclosed" : "§aopen") + "§e.");
    }
}
