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
    public static final ResourceLocation element_id = new ResourceLocation(MODID, "test");
    public static final ResourceLocation element_id2 = new ResourceLocation(MODID, "test_2");
    @Override
    public void register(IWailaCommonRegistration registration) {
        //TODO register data providers
    }


    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(TestJadeProvider.INSTANCE, LivingEntity.class);
        registration.registerBlockComponent(TestJadeProviderBlock.INSTANCE, Block.class);
    }
}
