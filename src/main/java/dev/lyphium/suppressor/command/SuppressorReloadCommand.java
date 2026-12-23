package dev.lyphium.suppressor.command;

import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.lyphium.suppressor.manager.RegionManager;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import lombok.Getter;
import net.kyori.adventure.text.Component;

public final class SuppressorReloadCommand implements SubCommand {

    @Getter
    private final String name = "reload";

    @Getter
    private final Component description = Component.translatable("suppressor.command.suppressor.reload.description");

    private final RegionManager regionManager;

    public SuppressorReloadCommand(RegionManager regionManager) {
        this.regionManager = regionManager;
    }

    public LiteralCommandNode<CommandSourceStack> construct() {
        return Commands.literal(name)
                .executes(ctx -> {
                    try {
                        regionManager.loadRegions();

                        ctx.getSource().sendReply(Component.translatable("suppressor.chat.prefix").append(Component.translatable("suppressor.command.suppressor.reload.success")));
                        return 1;
                    } catch (Exception e) {
                        ctx.getSource().sendReply(Component.translatable("suppressor.chat.prefix").append(Component.translatable("suppressor.command.suppressor.reload.failure")));
                        return 0;
                    }
                })
                .build();
    }
}
