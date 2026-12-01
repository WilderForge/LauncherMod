package com.wildermods.multimyth.mixin.strip;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.wildermods.wilderforge.api.mixins.v1.Cast;
import com.wildermods.wilderforge.api.mixins.v1.Impossible;
import com.worldwalkergames.legacy.game.model.status.AspectIndex;
import com.worldwalkergames.legacy.server.context.ClassLevelData;
import com.worldwalkergames.legacy.server.context.ServerDataContext;

import static com.wildermods.wilderforge.api.mixins.v1.Descriptor.*;

import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

@Mixin(ServerDataContext.class)
public class ServerContextStripper {
	
	@WrapMethod(method = "loadDataObject")
	public <T> T dontLoadSpecificDataObjects(Class<T> type, String dataPath, Operation<T> original) {
		if(
			type == ClassLevelData.class
		) {
			return null;
		}
		else if (type.isArray()) {
			return Cast.from(Array.newInstance(type.getComponentType(), 0));
		}
		else {
			return original.call(type, dataPath);
		}
	}
	
	@WrapOperation(
		method = "modsChanged",
		at = @At(
			value = "INVOKE",
			target = "initialize(Lcom/worldwalkergames/legacy/game/model/status/AspectIndex;)" + VOID),
		require = 2
	)
	private void dontInitializeClassLevelData(ClassLevelData data, AspectIndex index, Operation<Void> original) {
		//NO-OP
	}
	
	@WrapWithCondition(
		method = "modsChanged",
		at = @At(
			value = "INVOKE",
			target = "Lcom/worldwalkergames/legacy/game/model/SkinBuilder;validateRigInfo"
		),
		require = 1
	)
	private boolean dontValidateRigInfo(ServerDataContext thiz, boolean force) {
		return false;
	}
	
	@WrapOperation(
	    method = {"createStringLookup", "reloadText"},
	    at = @At(
	        value = "INVOKE",
	        target = "Ljava/util/ResourceBundle;getBundle(Ljava/lang/String;Ljava/util/Locale;Ljava/util/ResourceBundle$Control;)Ljava/util/ResourceBundle;"
	    ),
	    require = 2
	)
	private ResourceBundle emptyMissingBundle(
	    String bundleName,
	    Locale locale,
	    ResourceBundle.Control control,
	    Operation<ResourceBundle> original
	) {
	    try {
	        return original.call(bundleName, locale, control);
	    }
	    catch (MissingResourceException e) {
	        try {
	            return new PropertyResourceBundle(new StringReader(""));
	        }
	        catch (IOException impossible) {
	            return Impossible.error();
	        }
	    }
	}
}
