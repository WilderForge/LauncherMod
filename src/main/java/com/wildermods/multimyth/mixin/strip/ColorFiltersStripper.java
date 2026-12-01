package com.wildermods.multimyth.mixin.strip;

import org.spongepowered.asm.mixin.Mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.worldwalkergames.legacy.game.model.render.ColorFilters;
import com.worldwalkergames.legacy.server.context.ServerDataContext;

@Mixin(ColorFilters.class)
public class ColorFiltersStripper {

	@WrapMethod(method = "load")
	private static void dontLoad(ServerDataContext context, Operation<Void> original) {
		//NO-OP
	}
	
}
