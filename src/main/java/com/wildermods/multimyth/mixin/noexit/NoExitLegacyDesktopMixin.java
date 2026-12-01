package com.wildermods.multimyth.mixin.noexit;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.worldwalkergames.legacy.LegacyDesktop;
import com.worldwalkergames.logging.ALogger;

@Mixin(value = LegacyDesktop.class, remap = false)
public class NoExitLegacyDesktopMixin {

	private static @Final @Shadow ALogger LOGGER;
	
	@WrapOperation(
		method = { "dispose" },
		at = @At(
			value = "INVOKE",
			target = "Ljava/lang/System;exit(I)V"
		),
		require = 1
	)
	private void noExit(int status, Operation<Void> original, @Local Throwable exitCause) throws Throwable {
		throw exitCause;
	}
	
	@WrapMethod(
		method = "fatalError",
		require = 1
	)
	private void onFatalError(Throwable err, Operation<Void> original) throws Throwable {
		try {
			original.call(err);
		}
		catch(Throwable t) {
			if(err != t) {
				err.addSuppressed(t);
			}
		}
		LOGGER.log4("A fatal error ocurred:", err);
		throw err;
	}
	
	
	
}
