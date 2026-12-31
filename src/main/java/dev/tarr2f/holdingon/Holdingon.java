package dev.tarr2f.holdingon;

import org.slf4j.Logger;
import org.vmstudio.visor.api.VisorAPI;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Holdingon.MODID)
public class Holdingon {
    public static final String MODID = "holdingon";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Holdingon(IEventBus modEventBus, ModContainer modContainer) {
        VisorAPI.registerAddon(new AddonRegisterer());
    }
}
