package dev.tarr2f.holdingon;

import org.vmstudio.visor.api.common.addon.VisorAddon;

import net.minecraft.network.chat.Component;

public class AddonRegisterer implements VisorAddon{
    public Component getAddonName() {
        return Component.literal("Holding on");
    }

    public String getAddonId() {
        return "holdingon";
    }

    public String getModId() {
        return "holdingon";
    }

    @Override
    public void onAddonLoad() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onAddonLoad'");
    }
}
