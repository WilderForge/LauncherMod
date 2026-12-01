package com.wildermods.multimyth.mixin.strip;

import org.spongepowered.asm.mixin.Mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.worldwalkergames.legacy.game.model.status.AspectIndex;

@Mixin(AspectIndex.class)
public class AspectIndexStripper {

	@WrapMethod(
		method = "loadTargetTemplates"
	)
	private void dontLoadTargetTemplates(Operation<Void> original) {
		//NO-OP
	}
}
