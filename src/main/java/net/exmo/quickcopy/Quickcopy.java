package net.exmo.quickcopy;

import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.registries.ForgeRegistries;
import org.lwjgl.glfw.GLFW;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.logging.LogUtils;

import io.netty.util.internal.StringUtil;

import org.slf4j.Logger;

import java.util.Optional;

@OnlyIn(Dist.CLIENT)
@Mod(Quickcopy.MODID)
public class Quickcopy {

    public static final String MODID = "quickcopy";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Quickcopy() {
        MinecraftForge.EVENT_BUS.register(this);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Bus.MOD, value = Dist.CLIENT)
    public static class KeyBindings {

        @SubscribeEvent
        public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
            event.register(COPY_INFO);
        }

        public static final KeyMapping COPY_INFO = new KeyMapping("key.quickcopy.copy",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_ALT,
                "key.categories.quickcopy");
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Bus.FORGE, value = Dist.CLIENT)
    public static class TooltipTracker {
        public static ItemStack hoveredStack = ItemStack.EMPTY;

        @SubscribeEvent
        public static void onTooltipGather(RenderTooltipEvent.GatherComponents event) {
            hoveredStack = event.getItemStack();
        }

        @SubscribeEvent
        public static void renderTooltip(ItemTooltipEvent event) {
            if (!Config.isEnable.get()) {
                return;
            }
            var keyName = KeyBindings.COPY_INFO.getTranslatedKeyMessage().getString();
            var tooltip = Component.translatable("tootip.quickcopy.tooltip", keyName);
            if (Config.showTip.get()) {
                event.getToolTip().add(tooltip);
            }
        }

        @SubscribeEvent
        public static void onClientTick(ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END)
                return;

            if (Minecraft.getInstance().screen == null) {
                hoveredStack = ItemStack.EMPTY;
            }
        }

        // 处理在GUI的按键事件，用于复制物品ID
        @SubscribeEvent
        public static void onGuiKeyPress(ScreenEvent.KeyPressed.Pre event) {
            var key = InputConstants.getKey(event.getKeyCode(), event.getScanCode());
            if (key != null && KeyBindings.COPY_INFO.isActiveAndMatches(key)) {
                executeCopy(hoveredStack);
            }
        }

        public static void executeCopy(ItemStack itemStack) {
            if (itemStack.isEmpty()) {
                return;
            }
            var item = itemStack.getItem();

            if (ModList.get().isLoaded(SlashBlade.MODID) && item instanceof ItemSlashBlade) {
                var info = Optional.ofNullable(itemStack.getTag())
                        .map(tag -> tag.getCompound("bladeState"))
                        .map(compound -> compound.getString("translationKey")).orElse("");
                copyToClipboard(info);
                return;
            }

            var key = ForgeRegistries.ITEMS.getKey(item).toString();
            if (itemStack.hasTag() && Config.withTag.get()) {
                key += itemStack.getTag();
            }
            copyToClipboard(key);
        }

        public static void copyToClipboard(String str) {
            if (StringUtil.isNullOrEmpty(str) || Minecraft.getInstance().keyboardHandler.getClipboard().equals(str))
                return;
            Component message = Optional
                    .ofNullable(Component.translatable("message.quickcopy.completed").append(Component.literal(str)))
                    .orElse(Component.literal("获取到空的内容"));
            Minecraft.getInstance().getChatListener().handleSystemMessage(message, false);
            Minecraft.getInstance().keyboardHandler.setClipboard(str);
        }
    }
}
