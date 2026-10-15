package foo.starred.athen.mixin.mixins.feature.general.coloredenchants;

import foo.starred.athen.modules.impl.general.ColoredEnchants;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.FormattedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = GuiGraphicsExtractor.class, priority = Integer.MAX_VALUE)
public class GuiGraphicsExtractorMixin {
    // Highest priority so coloring runs after other SHOW_TEXT argument modifiers.
    @ModifyArg(method = "componentHoverEffect", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"), index = 0)
    private FormattedText athen$colorChatTooltip(FormattedText tooltip) {
        return ColoredEnchants.colorChatHover(tooltip);
    }
}
