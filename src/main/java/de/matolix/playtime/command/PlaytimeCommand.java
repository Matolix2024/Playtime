package de.matolix.playtime.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import de.matolix.playtime.Main;
import de.matolix.playtime.gui.PlaytimeGUI;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PlaytimeCommand {

    private final Main main;

    public PlaytimeCommand(Main main) {
        this.main = main;
    }

    public LiteralCommandNode<CommandSourceStack> build() {
        return Commands.literal("playtime")
                .executes(this::openPlaytimeMenu)
                .then(Commands.argument("invalid", StringArgumentType.greedyString())
                        .executes(this::sendWrongCommand)
                )
                .build();
    }

    private int openPlaytimeMenu(CommandContext<CommandSourceStack> ctx) {
        CommandSender sender = ctx.getSource().getSender();
        if (!(sender instanceof Player player)) {
            return Command.SINGLE_SUCCESS;
        }

        new PlaytimeGUI(this.main).openGUI(player);
        return Command.SINGLE_SUCCESS;
    }

    private int sendWrongCommand(CommandContext<CommandSourceStack> ctx) {
        CommandSender sender = ctx.getSource().getSender();
        String wrongCommand = this.main.getConfig().getString("messages.wrong-command", "<red>Wrong! Usage: /playtime");
        sender.sendMessage(MiniMessage.miniMessage().deserialize(wrongCommand));
        return Command.SINGLE_SUCCESS;
    }
}