package io.github.ciilu.mcmodsplashpp;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import zone.rong.mixinbooter.Context;
import zone.rong.mixinbooter.ILateMixinLoader;
import zone.rong.mixinbooter.MixinLoader;

import java.util.Collections;
import java.util.List;

@Mod(modid="mcmodsplashpp",name="McmodSplashpp",version="2.0",dependencies="required-after:FML")
public class Mcmodsplashpp  implements ILateMixinLoader {
    public static final Logger LOGGER = LogManager.getLogger();

    @Override
    public List<String> getMixinConfigs() {
        return Collections.singletonList("mcmodsplashpp.mixin.json");
    }
}
