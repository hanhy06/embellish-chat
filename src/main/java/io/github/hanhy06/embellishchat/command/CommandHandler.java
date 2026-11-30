package io.github.hanhy06.embellishchat.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.github.hanhy06.embellishchat.EmbellishChat;
import io.github.hanhy06.embellishchat.config.Config;
import io.github.hanhy06.embellishchat.config.ConfigListener;
import io.github.hanhy06.embellishchat.mixin.CommandBoxAccessor;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;

public class CommandHandler implements ConfigListener {
    @Override
    public void onConfigReload(Config newConfig) {
        String alias = newConfig.command_alias();
        if (alias == null || alias.isBlank()) {
            return;
        }

        EmbellishChat.SERVER.executeIfPossible(() -> {
            Commands commands = EmbellishChat.SERVER.getCommands();
            registerAlias(((CommandBoxAccessor<?>) commands.parseBox()).embellishChat$getDispatcher(), alias);
            registerAlias(((CommandBoxAccessor<?>) commands.suggestionBox()).embellishChat$getDispatcher(), alias);

            for (ServerPlayer player : EmbellishChat.SERVER.getPlayerList().getPlayers()) {
                commands.sendCommands(player);
            }
        });
    }

    private static <S> void registerAlias(CommandDispatcher<S> dispatcher, String alias) {
        if (dispatcher.getRoot().getChild(alias) != null) return;

        var target = dispatcher.getRoot().getChild(EmbellishChat.MOD_ID);
        dispatcher.register(LiteralArgumentBuilder.<S>literal(alias)
                .requires(target.getRequirement())
                .redirect(target));
    }

    public static void registerCommand(){
        AdminCommand.registerCommand();
        UserCommand.registerCommand();
    }
}
