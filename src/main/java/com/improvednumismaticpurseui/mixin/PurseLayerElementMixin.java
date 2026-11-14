package com.improvednumismaticpurseui.mixin;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.client.gui.PurseLayerElement;
import com.glisco.numismaticoverhaul.currency.CurrencyResolver;
import io.wispforest.owo.ui.component.LabelComponent;
import io.wispforest.owo.ui.container.StackLayout;
import java.lang.ref.WeakReference;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = PurseLayerElement.class, remap = false)
public abstract class PurseLayerElementMixin {
    @Unique
    private WeakReference<StackLayout> inpu$currentPopup = new WeakReference<>(null);

    @Unique
    private long inpu$lastBalance = Long.MIN_VALUE;

    @Redirect(
            method = "accept(Lio/wispforest/owo/ui/layers/Layer$Instance;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/glisco/numismaticoverhaul/NumismaticOverhaul;id(Ljava/lang/String;)Lnet/minecraft/class_2960;"
            ),
            remap = false
    )
    private Identifier inpu$useImprovedPurseModel(String path) {
        return new Identifier("improved_numismatic_purse_ui", path);
    }

    @ModifyVariable(
            method = "accept(Lio/wispforest/owo/ui/layers/Layer$Instance;)V",
            at = @At("STORE"),
            ordinal = 0,
            remap = false
    )
    private StackLayout inpu$capturePopup(StackLayout popup) {
        this.inpu$currentPopup = new WeakReference<>(popup);
        this.inpu$lastBalance = Long.MIN_VALUE;
        this.inpu$updateAvailableLabels(popup);
        return popup;
    }

    @ModifyArg(
            method = "accept(Lio/wispforest/owo/ui/layers/Layer$Instance;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/fabricmc/fabric/api/event/Event;register(Ljava/lang/Object;)V"
            ),
            index = 0,
            remap = false
    )
    private Object inpu$replaceNativeTooltipRefresh(Object originalListener) {
        return (ScreenEvents.AfterRender) (screen, drawContext, mouseX, mouseY, tickDelta) -> {
            StackLayout popup = this.inpu$currentPopup.get();
            if (popup != null && popup.hasParent()) {
                this.inpu$updateAvailableLabels(popup);
            }
        };
    }

    @Unique
    private void inpu$updateAvailableLabels(StackLayout popup) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }

        long balance = Math.max(0L, ModComponents.CURRENCY.get(client.player).getValue());
        if (balance == this.inpu$lastBalance) {
            return;
        }

        long[] split = CurrencyResolver.splitValues(balance);
        inpu$setLabel(popup, "available-gold-count", split[2]);
        inpu$setLabel(popup, "available-silver-count", split[1]);
        inpu$setLabel(popup, "available-bronze-count", split[0]);
        this.inpu$lastBalance = balance;
    }

    @Unique
    private static void inpu$setLabel(StackLayout popup, String id, long value) {
        LabelComponent label = popup.childById(LabelComponent.class, id);
        if (label != null) {
            label.text(Text.literal(Long.toString(value)));
        }
    }
}
