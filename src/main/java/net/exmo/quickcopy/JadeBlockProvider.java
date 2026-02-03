package net.exmo.quickcopy;

import net.exmo.quickcopy.Quickcopy.KeyBindings;
import net.exmo.quickcopy.Quickcopy.TooltipTracker;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import snownee.jade.api.*;
import snownee.jade.api.config.IPluginConfig;

public enum JadeBlockProvider implements IBlockComponentProvider {
    INSTANCE;

    @Override
    public ResourceLocation getUid() {
        return JadeSupport.blockProviderId;
    }

    @Override
    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {
        if (!Config.isEnable.get()) {
            return;
        }
        if (!KeyBindings.COPY_INFO.isDown())
            return;

        ResourceLocation key = ForgeRegistries.BLOCKS.getKey(blockAccessor.getBlock());
        String string = key.toString();
        TooltipTracker.copyToClipboard(string);

    }
}
