package net.exmo.quickcopy;


import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.ConfigValue;

public class Config {
    public static ConfigValue<Boolean> isEnable;
    public static ConfigValue<Boolean> showTip;
    public static ConfigValue<Boolean> withTag;
    public static final ForgeConfigSpec SPEC;
    Config(ForgeConfigSpec.Builder builder) {
        isEnable = builder.comment("是否开启").define("isEnable", true);
        showTip = builder.comment("是否显示提示").define("ShowTooltip", true);
        withTag = builder.comment("复制时是否包含NBT标签").define("withTag", false);
    }

    static {
        SPEC = new ForgeConfigSpec.Builder().configure(Config::new).getRight();
    }
}
