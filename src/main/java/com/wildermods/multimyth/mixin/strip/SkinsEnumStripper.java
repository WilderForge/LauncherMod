package com.wildermods.multimyth.mixin.strip;

import java.util.ArrayList;
import java.util.Arrays;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import com.worldwalkergames.legacy.context.ClientDataContext.Skins;

@Mixin(Skins.class)
public abstract class SkinsEnumStripper {
	
	private static @Mutable @Shadow Skins[] $VALUES;
	static {
		ArrayList<Skins> vals = new ArrayList<>();
		vals.addAll(Arrays.asList($VALUES));
		vals.remove(Skins.WORLD_MAP);
		vals.remove(Skins.HUMAN_RIG);
		vals.remove(Skins.MAP_BACKGROUND);
		vals.remove(Skins.TILE_FEEDBACK);
		vals.remove(Skins.COMIC_PARTS);
		vals.remove(Skins.DOOM_CARDS);
		vals.remove(Skins.DUNGEON_ACHIEVEMENTS);
		$VALUES = vals.toArray(new Skins[] {});
	}
	
}
