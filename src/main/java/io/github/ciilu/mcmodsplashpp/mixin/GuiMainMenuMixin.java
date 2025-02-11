package io.github.ciilu.mcmodsplashpp.mixin;

import io.github.ciilu.mcmodsplashpp.Mcmodsplashpp;
import io.github.ciilu.mcmodsplashpp.SplashUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.resources.Language;
import net.minecraft.client.resources.LanguageManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiMainMenu.class)
public class GuiMainMenuMixin {
    @Shadow
    private String splashText;

    @Inject(method = "initGui()V", at = @At("RETURN"))
    public void injectSplash(CallbackInfo ci) {
        LanguageManager languagemanager = Minecraft.getMinecraft().getLanguageManager();
        Language currentLanguage = languagemanager.getCurrentLanguage();
        if ("zh_cn".equals(currentLanguage.getLanguageCode())) {
            String splash = new SplashUtils().getOnlineSplash();
            if (splash == null) {
                Mcmodsplashpp.LOGGER.warn("在从MC百科获取标语时发生错误 回退到原版标语...");
            } else {
                this.splashText = splash;
            }
        } else {
            Mcmodsplashpp.LOGGER.warn("当前游戏语言非简体中文 回退到原版标语...");
        }

    }
}
