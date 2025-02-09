package io.github.ciilu.mcmodsplashpp.mixin;

import io.github.ciilu.mcmodsplashpp.Mcmodsplashpp;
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
        String splash = new SplashUtils().getOnlineSplash();
       if(splash != null) {
           cir.setReturnValue(new SplashRenderer(splash));
       }else {
           Mcmodsplashpp.LOGGER.warn("在从 MC百科 获取标语时发生错误，回退到原版标语...");
       }
    }
}
