package io.github.ciilu.mcmodsplashpp.mixin;

import io.github.ciilu.mcmodsplashpp.SplashUtils;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.resources.SplashManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SplashManager.class)
public class SplashManagerMixin {
    @Inject(method = "getSplash",cancellable = true, at=@At("RETURN"))
    public void injectSplash(CallbackInfoReturnable<SplashRenderer> cir) {
        SplashUtils splashUtils = new SplashUtils();
        cir.setReturnValue(new SplashRenderer(splashUtils.getOnlineSplash()));
    }
}
