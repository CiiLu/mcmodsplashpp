package io.github.ciilu.mcmodspp.mixin;

import io.github.ciilu.mcmodspp.McmodSplashpp;
import io.github.ciilu.mcmodspp.SplashUtils;
import net.minecraft.client.Minecraft;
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
        LanguageManager languagemanager = Minecraft.getInstance().getLanguageManager();
        LanguageDefinition currentLanguage = languagemanager.getLanguage();
        if ("zh_cn".equalsIgnoreCase(currentLanguage.getCode())) {
            String splash = new SplashUtils().getOnlineSplash();
            if (splash == null) {
                McmodSplashpp.LOGGER.warn("在从MC百科获取标语时发生错误 回退到原版标语...");
            } else {
                this.splashText = splash;
            }
        } else {
			McmodSplashpp.LOGGER.warn("当前游戏语言非简体中文 回退到原版标语...");
        }
    }
}
