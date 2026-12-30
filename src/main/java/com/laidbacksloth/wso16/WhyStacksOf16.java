package com.laidbacksloth.wso16;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;

public class WhyStacksOf16 implements ModInitializer {
    @Override
    public void onInitialize() {
        // Match vanilla and modded items once their default components are available.
        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(
            item -> item.getDefaultMaxStackSize() == 16,
            (builder, item) -> builder.set(DataComponents.MAX_STACK_SIZE, 64)
        ));
    }
}
