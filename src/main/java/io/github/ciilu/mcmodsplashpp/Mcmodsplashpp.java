package io.github.ciilu.mcmodsplashpp;

import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

import java.util.Objects;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Mcmodsplashpp.MODID)
public class Mcmodsplashpp {
    public static final String MODID = "mcmodsplashpp";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static SplashRenderer getMcmodSplash() {
        String splash = new SplashUtils().getOnlineSplash();
        return new SplashRenderer(Objects.requireNonNullElse(splash, "null!"));

    }
}
