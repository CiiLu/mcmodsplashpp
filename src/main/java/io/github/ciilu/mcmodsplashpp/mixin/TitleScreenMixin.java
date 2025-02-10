package io.github.ciilu.mcmodsplashpp.mixin;

import io.github.ciilu.mcmodsplashpp.Mcmodsplashpp;
import io.github.ciilu.mcmodsplashpp.SplashUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.resource.language.LanguageDefinition;
import net.minecraft.client.resource.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    @Shadow
    private String splashText;

    @Inject(method = "init", at = @At("RETURN"))
    public void inject(CallbackInfo ci) {
        LanguageManager languagemanager = MinecraftClient.getInstance().getLanguageManager();
        LanguageDefinition currentLanguage = languagemanager.getLanguage();
        if ("zh_cn".equalsIgnoreCase(currentLanguage.getCode())) {
            String splash = new SplashUtils().getOnlineSplash();
            if (splash == null) {
                Mcmodsplashpp.LOGGER.warning("在从MC百科获取标语时发生错误 回退到原版标语...");
            } else {
                this.splashText = splash;
            }
        } else {
            Mcmodsplashpp.LOGGER.warning("当前游戏语言非简体中文 回退到原版标语...");
        }
    }
}
