package com.spectrasonic.DimensionControl.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.*;
import com.spectrasonic.DimensionControl.config.DimensionsConfig;
import lombok.RequiredArgsConstructor;
import org.bukkit.command.CommandSender;

@RequiredArgsConstructor
@CommandAlias("end")
@CommandPermission("dimensioncontrol.end")
@Description("Manage the End dimension")
public class EndCommand extends BaseCommand {

    private final DimensionsConfig dimensionsConfig;

    @Default
    public void onDefault(CommandSender sender) {
        sender.sendMessage("§eUsage: /end <open|close|status>");
    }

    @Subcommand("open")
    @Description("Open the End dimension")
    public void onOpen(CommandSender sender) {
        dimensionsConfig.open("end");
        sender.sendMessage("§aThe end has been opened!");
    }

    @Subcommand("close")
    @Description("Close the End dimension")
    public void onClose(CommandSender sender) {
        dimensionsConfig.close("end");
        sender.sendMessage("§aThe end has been closed!");
    }

    @Subcommand("status")
    @Description("Check the End dimension status")
    public void onStatus(CommandSender sender) {
        boolean isClosed = dimensionsConfig.isClosed("end");
        sender.sendMessage("§eThe end is currently " + (isClosed ? "§cclosed" : "§aopen") + "§e.");
    }
}
