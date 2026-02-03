package net.exmo.quickcopy;

import net.exmo.quickcopy.Quickcopy.KeyBindings;
import net.exmo.quickcopy.Quickcopy.TooltipTracker;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum JadeEntityProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public ResourceLocation getUid() {
        return JadeSupport.entityProviderId;
    }

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        if (!Config.isEnable.get()) {
            return;
        }
        if (!KeyBindings.COPY_INFO.isDown())
            return;

        ResourceLocation key = ForgeRegistries.ENTITY_TYPES.getKey(entityAccessor.getEntity().getType());
        String string = key.toString();
        TooltipTracker.copyToClipboard(string);
    }
}
