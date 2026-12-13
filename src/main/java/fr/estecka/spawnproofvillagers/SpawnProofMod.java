package fr.estecka.spawnproofvillagers;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.gamerule.v1.CustomGameRuleCategory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.world.rule.GameRule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class SpawnProofMod
implements ModInitializer
{
	static public final String MODID = "spawnproof-villagers";
	static public final Logger LOGGER = LoggerFactory.getLogger(MODID);

	static public final CustomGameRuleCategory CATEGORY = new CustomGameRuleCategory(
		Identifier.of(MODID, "gamerules"),
		Text.translatable("gamerule.category."+MODID).formatted(Formatting.YELLOW, Formatting.BOLD)
	);

	static public final GameRule<Integer> RANGE_RULE = GameRuleBuilder
		.forInteger(24)
		.category(CATEGORY)
		.range(0, 128)
		.buildAndRegister(Identifier.of(MODID, "spawnproofing.range"))
	;

	@Override
	public void onInitialize() {
		// Static init;
	}
}
