package com.wildermods.multimyth.mixin.strip;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.worldwalkergames.legacy.context.ClientDataContext;

@Mixin(ClientDataContext.class)
public class ClientContextStripper {
	
	@WrapMethod(
		method = "initializeHumanRig",
		require = 1
	)
	private void stripHumanRig(Operation<Void> original) {
		//NO-OP
	}
	
	@WrapWithCondition(
		method = "disposeCachedTextures",
		at = @At(
			value = "INVOKE",
			target = "clear()V"
		),
		require = 1
	)
	private boolean skinDisposeHandler(@Coerce Object skinAttachmentLoader) {
		return skinAttachmentLoader != null;
	}
	
	@WrapOperation(
	    method = "<init>",
	    at = @At(
	        value = "NEW",
	        target = "(Lcom/badlogic/gdx/files/FileHandle;Lcom/badlogic/gdx/files/FileHandle;Z)Lcom/badlogic/gdx/graphics/g2d/TextureAtlas$TextureAtlasData;"
	    ),
	    require = 1
	)
	private TextureAtlas.TextureAtlasData stripWorldAtlas(
	    FileHandle atlasFile,
	    FileHandle atlasFolder,
	    boolean flip,
	    Operation<TextureAtlas.TextureAtlasData> original
	) {
	    return new TextureAtlas.TextureAtlasData();
	}
}
