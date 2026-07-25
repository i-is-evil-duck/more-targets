package com.j3ly.taczmoretargets.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class MoreTargetsConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec.DoubleValue MAX_HEALTH = BUILDER
            .comment("Maximum health for multi-hit targets")
            .defineInRange("maxHealth", 20.0, 1.0, 1000.0);
    public static final ForgeConfigSpec.IntValue RESET_TICKS = BUILDER
            .comment("Ticks before a knocked-down target resets")
            .defineInRange("resetTicks", 100, 20, 600);
    public static final ForgeConfigSpec.IntValue HOSTAGE_PENALTY_SCORE = BUILDER
            .comment("Score penalty for hitting a hostage target")
            .defineInRange("hostagePenaltyScore", 5, 0, 100);
    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
