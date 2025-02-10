package io.github.ciilu.mcmodsplashpp.mixin;

import io.github.ciilu.mcmodsplashpp.Mcmodsplashpp;
import io.github.ciilu.mcmodsplashpp.SplashUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.SplashManager;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SplashManager.class)
public abstract class SplashManagerMixin {
    @Inject(method = "getSplash", cancellable = true, at = @At("RETURN"))
    public void injectSplash(CallbackInfoReturnable<String> cir) {
        LanguageManager languagemanager = Minecraft.getInstance().getLanguageManager();
        LanguageInfo currentLanguage = languagemanager.getSelected();
        if ("zh_cn".equals(currentLanguage.getCode())) {
            String splash = new SplashUtils().getOnlineSplash();
            if (splash == null) {
                Mcmodsplashpp.LOGGER.warn("在从MC百科获取标语时发生错误 回退到原版标语...");
            } else {
                cir.setReturnValue(splash);
            }
        } else {
            Mcmodsplashpp.LOGGER.warn("当前游戏语言非简体中文 回退到原版标语...");
        }
    }
}
