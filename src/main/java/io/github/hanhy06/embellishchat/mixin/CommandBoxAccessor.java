package io.github.hanhy06.embellishchat.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBox;
import net.minecraft.commands.ParseContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(CommandBox.class)
public interface CommandBoxAccessor<C extends ParseContext> {
    @Accessor("dispatcher")
    CommandDispatcher<C> embellishChat$getDispatcher();
}
