package fr.estecka.spawnproofvillagers;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class SpawnProofMod
implements ModInitializer
{
	static public final String MODID = "spawnproof-villagers";
	static public final Logger LOGGER = LoggerFactory.getLogger(MODID);

	static public final GameRuleCategory CATEGORY = GameRuleCategory.register(Identifier.fromNamespaceAndPath(MODID, "gamerules"));
	static public final GameRule<Integer> RANGE_RULE = GameRuleBuilder
		.forInteger(24)
		.category(CATEGORY)
		.range(0, 128)
		.buildAndRegister(Identifier.fromNamespaceAndPath(MODID, "spawnproofing.range"))
	;

	@Override
	public void onInitialize() {
		// Static init;
	}
}
