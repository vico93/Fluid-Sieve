package net.crioch.fluid_sieve;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.crioch.fluid_sieve.block.FluidSieveBlocks;
import net.crioch.fluid_sieve.item.FluidSieveItems;

public class FluidSieveMod implements ModInitializer {
    public static final String MOD_ID = "fluid_sieve";
    public static final ContextKeySet SIEVE_LOOT_PARAMS = new ContextKeySet.Builder()
            .required(LootContextParams.BLOCK_STATE)
            .required(LootContextParams.ORIGIN)
            .optional(LootContextParams.THIS_ENTITY)
            .optional(LootContextParams.TOOL)
            .build();

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.CONTEXT_KEY_SET,
                Identifier.fromNamespaceAndPath(MOD_ID, "sieve"), SIEVE_LOOT_PARAMS);
        FluidSieveBlocks.register();
        FluidSieveItems.register();
    }
}
