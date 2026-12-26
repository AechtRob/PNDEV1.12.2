package net.lepidodendron.procedure;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.lepidodendron.ElementsLepidodendronMod;
import net.lepidodendron.LepidodendronConfigPlants;
import net.lepidodendron.block.BlockLepidophloiosLeaves;
import net.lepidodendron.block.BlockLepidophloiosLog;
import net.minecraft.world.World;

@ElementsLepidodendronMod.ModElement.Tag
public class ProcedureWorldGenLepidophloiosYoung extends ElementsLepidodendronMod.ModElement {
	public ProcedureWorldGenLepidophloiosYoung(ElementsLepidodendronMod instance) {
		super(instance, 13);
	}

	public static void executeProcedure(Object2ObjectOpenHashMap<String, Object> dependencies) {
		World world = (World) dependencies.get("world");
		if (world == null) return;

		// The caller already selected a juvenile. Give each growth form equal weight.
		boolean generated = world.rand.nextBoolean()
				? ProcedureWorldGenLepidodendronYoung1.generate(dependencies, BlockLepidophloiosLog.block, BlockLepidophloiosLeaves.block)
				: ProcedureWorldGenLepidodendronYoung2.generate(dependencies, BlockLepidophloiosLog.block, BlockLepidophloiosLeaves.block);
		if (generated) {
			int x = (int) dependencies.get("x");
			int y = (int) dependencies.get("y");
			int z = (int) dependencies.get("z");
			ProcedureSpawnOdontopteris.executeProcedure(x, y + 2, z, world,
					LepidodendronConfigPlants.genOdontopterisLepidodendron, (boolean) dependencies.get("SaplingSpawn"));
		}
	}
}
