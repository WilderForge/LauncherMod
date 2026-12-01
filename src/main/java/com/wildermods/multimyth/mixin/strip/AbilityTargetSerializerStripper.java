package com.wildermods.multimyth.mixin.strip;

import org.spongepowered.asm.mixin.Mixin;

import com.badlogic.gdx.utils.Json;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.worldwalkergames.legacy.game.model.effect.AbilityTarget;
import com.worldwalkergames.legacy.game.model.effect.AbilityTarget.AbilityTargetSerializer;

@Mixin(AbilityTargetSerializer.class)
public class AbilityTargetSerializerStripper {

	@WrapMethod(method = "write")
	private void dontWrite(Json json, AbilityTarget object, Class knownType, Operation<Void> original) {
		json.writeObjectStart(object.getClass(), knownType);
		json.writeObjectEnd();
	}
	
}
