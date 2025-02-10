package io.github.ciilu.mcmodSplashPp.mixin;

import io.github.ciilu.mcmodSplashPp.Mcmodsplashpp;
import io.github.ciilu.mcmodSplashPp.SplashUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.resource.SplashTextResourceSupplier;
import net.minecraft.client.resource.language.LanguageDefinition;
import net.minecraft.client.resource.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SplashTextResourceSupplier.class)
public class SplashTextResourceSupplierMixin {
    @Inject(method = "get", cancellable = true, at = @At("RETURN"))
    public void injectSplash(CallbackInfoReturnable<String> cir) {
        LanguageManager languagemanager = MinecraftClient.getInstance().getLanguageManager();
        LanguageDefinition currentLanguage = languagemanager.getLanguage();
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
