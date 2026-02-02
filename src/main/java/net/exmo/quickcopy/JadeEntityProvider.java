package net.exmo.quickcopy;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

import static net.exmo.quickcopy.Quickcopy.isKeyDown;

public enum JadeEntityProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public ResourceLocation getUid() {
        return JadeSupport.entityProviderId;
    }
    
    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        if (Screen.hasAltDown()) {
            if (isKeyDown) {

                ResourceLocation key = ForgeRegistries.ENTITY_TYPES.getKey(entityAccessor.getEntity().getType());
                String string = key.toString();
                if (!Minecraft.getInstance().keyboardHandler.getClipboard().equals(string)) {

                    Minecraft.getInstance().getChatListener().handleSystemMessage(Component.translatable("message.quickcopy.3").append(Component.literal(string)), false);

                    Minecraft.getInstance().keyboardHandler.setClipboard(string);

                }
            }
        }

    }
}
