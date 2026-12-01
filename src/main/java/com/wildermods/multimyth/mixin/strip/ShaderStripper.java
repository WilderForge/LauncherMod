package com.wildermods.multimyth.mixin.strip;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.worldwalkergames.legacy.context.LegacyShaders;
import static com.wildermods.wilderforge.api.mixins.v1.Descriptor.*;

@Mixin(LegacyShaders.class)
public class ShaderStripper {

	@WrapMethod(method = "loadAll")
	private void dontLoadShaders(Operation<Void> original) {
		//NO-OP
	}
	
	@WrapWithCondition(
		method = "dispose()V",
		at = @At(
			value = "INVOKE",
			target = "Lcom/badlogic/gdx/graphics/glutils/ShaderProgram;dispose()" + VOID
		),
		require = 12
	)
	private boolean doDispose(ShaderProgram shader) {
		return shader != null;
	}
}
