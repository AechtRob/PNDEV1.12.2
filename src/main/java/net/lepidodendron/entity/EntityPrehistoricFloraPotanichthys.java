
package net.lepidodendron.entity;

import net.lepidodendron.block.base.IAdvancementGranter;
import net.lepidodendron.util.CustomTrigger;
import net.lepidodendron.util.ModTriggers;
import net.minecraft.world.World;

public class EntityPrehistoricFloraPotanichthys extends EntityPlaceholderEntity implements IAdvancementGranter {

	@Override
	public CustomTrigger getModTrigger() {
		return ModTriggers.CLICK_POTANICHTHYS;
	}


	public EntityPrehistoricFloraPotanichthys(World world) {
		super(world);
	}
}



