package fr.estecka.spawnproofvillagers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import fr.estecka.spawnproofvillagers.SpawnProofMod;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.NaturalSpawner;

@Mixin(NaturalSpawner.class)
public class SpawnHelperMixin
{
	@WrapOperation(
		method = "spawnCategoryForPosition (Lnet/minecraft/world/entity/MobCategory;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/NaturalSpawner$SpawnPredicate;Lnet/minecraft/world/level/NaturalSpawner$AfterSpawnCallback;)V", 
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/server/level/ServerLevel.getNearestPlayer (DDDDZ)Lnet/minecraft/world/entity/player/Player;"),
		expect = 1
	)
	static private Player	getClosestVillager(ServerLevel world, double x, double y, double z, double maxDistance, boolean ignoreCreative, Operation<Player> original, @Share("closest") LocalBooleanRef villagerInRange){
		int rangeMax = world.getGameRules().get(SpawnProofMod.RANGE_RULE);
		double squaredMax = rangeMax*rangeMax;

		for(Entity entity : world.getAllEntities())
		if (entity instanceof Villager && entity.distanceToSqr(x,y,z) <= squaredMax)
		{
			villagerInRange.set(true);
			break;
		}

		return original.call(world, x, y, z, maxDistance, ignoreCreative);
	}

	@ModifyExpressionValue(
		method = "spawnCategoryForPosition (Lnet/minecraft/world/entity/MobCategory;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/NaturalSpawner$SpawnPredicate;Lnet/minecraft/world/level/NaturalSpawner$AfterSpawnCallback;)V",
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/world/entity/player/Player.distanceToSqr (DDD)D"),
		expect = 1
	)
	static private double	getClosestDistance(double original, @Share("closest") LocalBooleanRef isvillagerInRange){
		if (isvillagerInRange.get())
			return 0;
		else
			return original;
	}
}
