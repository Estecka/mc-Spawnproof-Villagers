package fr.estecka.spawnproofvillagers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.serialization.Dynamic;
import net.minecraft.util.datafix.fixes.GameRuleRegistryFix;

@Mixin(GameRuleRegistryFix.class)
public abstract class GameRuleRegistryFixMixin
{
	@Shadow static private Dynamic<?> convertBoolean (Dynamic<?> dynamic) { throw new AssertionError(); }

	@ModifyReturnValue(
		method = "lambda$makeRule$2",
		at = @At("RETURN")
	)
	static private <T> Dynamic<T> RenameGamerules(Dynamic<T> original)
	{
		return original
			.renameAndFixField("spawnproof-villagers.spawnproofing.range", "spawnproof-villagers:spawnproofing.range", GameRuleRegistryFixMixin::convertBoolean)
			;
	}
}
