package net.exmo.quickcopy;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

import static net.exmo.quickcopy.Quickcopy.MODID;

@WailaPlugin
public class JadeSupport implements IWailaPlugin {
    public static final ResourceLocation entityProviderId = new ResourceLocation(MODID, "entity");
    public static final ResourceLocation blockProviderId = new ResourceLocation(MODID, "block");
    @Override
    public void register(IWailaCommonRegistration registration) {
        //TODO register data providers
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(JadeEntityProvider.INSTANCE, LivingEntity.class);
        registration.registerBlockComponent(JadeBlockProvider.INSTANCE, Block.class);
    }
}
