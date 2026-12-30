
package net.lepidodendron.entity;

import net.ilexiconn.llibrary.client.model.tools.ChainBuffer;
import net.ilexiconn.llibrary.server.animation.Animation;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.base.IAdvancementGranter;
import net.lepidodendron.entity.ai.AmphibianWander;
import net.lepidodendron.entity.ai.DietString;
import net.lepidodendron.entity.ai.EatItemsEntityPrehistoricFloraAgeableBaseAI;
import net.lepidodendron.entity.ai.EntityMateAIAgeableBase;
import net.lepidodendron.entity.base.EntityPrehistoricFloraSwimmingAmphibianBase;
import net.lepidodendron.entity.util.ITrappableWater;
import net.lepidodendron.util.CustomTrigger;
import net.lepidodendron.util.ModTriggers;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.commons.lang3.ArrayUtils;

import javax.annotation.Nullable;

public class EntityPrehistoricFloraNeoceratodus extends EntityPrehistoricFloraSwimmingAmphibianBase implements ITrappableWater, IAdvancementGranter {

	public BlockPos currentTarget;
	@SideOnly(Side.CLIENT)
	public ChainBuffer chainBuffer;
	private int animationTick;
	private Animation animation = NO_ANIMATION;

	public EntityPrehistoricFloraNeoceratodus(World world) {
		super(world);
		setSize(0.8F, 0.3F);
		minWidth = 0.4F;
		maxWidth = 0.8F;
		maxHeight = 0.3F;
		maxHealthAgeable = 12.0D;
	}

	public static String getHabitat() {
		return I18n.translateToLocal("helper.pf_aquatic.name");
	}

	@Override
	public boolean canJumpOutOfWater() {
		return false;
	}

	@Override
	public boolean dropsEggs() {
		return true;
	}

	@Override
	public boolean laysEggs() {
		return false;
	}

	@Override
	public boolean isSmall() {
		return true;
	}

	public static String getPeriod() {return "Early Cretaceous - Late Cretaceous - Paleogene  - Neogene - Pleistocene [ - present]";}

	//public static String getHabitat() {return "Aquatic";}

	//@Override
	//protected float getAISpeedFish() {
	//	return 0.185f;
	//}

	@Override
	protected float getAISpeedSwimmingAmphibian() {
		if (this.isReallyInWater()) {
			return 0.185f;
		}
		return 0.22F;
	}

	@Override
	public int WaterDist() {
		int i = (int) LepidodendronConfig.waterCeratodus;
		if (i > 16) {i = 16;}
		if (i < 1) {i = 1;}
		return i;
	}

	@Override
	public int getAdultAge() {
		return 10000;
	}

	@Override
	public boolean isBase() {
		return true;
	}

	@Override
	public int getAnimationTick() {
		return getAnimationTick();
	}

	@Override
	public void setAnimationTick(int tick) {
		animationTick = tick;
	}

	@Override
	public Animation getAnimation() {
		return null;
	}

	@Override
	public void setAnimation(Animation animation) {
		this.animation = animation;
	}

	@Override
	public Animation[] getAnimations() {
		return null;
	}

	protected void initEntityAI() {
		tasks.addTask(0, new EntityMateAIAgeableBase(this, 1));
		tasks.addTask(1, new AmphibianWander(this, NO_ANIMATION,1, 20));
		this.targetTasks.addTask(0, new EatItemsEntityPrehistoricFloraAgeableBaseAI(this, 1));
	}

	@Override
	public String[] getFoodOreDicts() {
		return ArrayUtils.addAll(DietString.FISHFOOD);
	}

	@Override
	public boolean isAIDisabled() {
		return false;
	}

	@Override
	public EnumCreatureAttribute getCreatureAttribute() {
		return EnumCreatureAttribute.UNDEFINED;
	}

	@Override
	protected boolean canDespawn() {
		return false;
	}

	@Override
	protected void applyEntityAttributes() {
		super.applyEntityAttributes();
		this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(20.0D);
		this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.25D);
	}

	@Override
	public SoundEvent getAmbientSound() {
		return (SoundEvent) SoundEvent.REGISTRY.getObject(new ResourceLocation(""));
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return (SoundEvent) SoundEvent.REGISTRY.getObject(new ResourceLocation("entity.generic.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return (SoundEvent) SoundEvent.REGISTRY.getObject(new ResourceLocation("entity.generic.death"));
	}

	@Override
	protected float getSoundVolume() {
		return 1.0F;
	}

	@Override
	public void onLivingUpdate() {
		super.onLivingUpdate();
		//this.renderYawOffset = this.rotationYaw;
	}

	@Override
	public int airTime() {
		return 10000;
	}

	@Nullable
	protected ResourceLocation getLootTable() {
		return LepidodendronMod.NEOCERATODUS_LOOT;
	}
	//Rendering taxidermy:
	//--------------------


	@Nullable
	@Override
	public CustomTrigger getModTrigger() {
		return ModTriggers.CLICK_NEOCERATODUS;
	}

    // Taxidermy display
    public static double offsetWall(String variant) { return -0.013; }
    public static double upperfrontverticallinedepth(String variant) { return 0.0; }
    public static double upperfrontlineoffset(String variant) { return 0.0; }
    public static double upperfrontlineoffsetperpendiular(String variant) { return 0.0; }
    public static double upperbackverticallinedepth(String variant) { return 0.0; }
    public static double upperbacklineoffset(String variant) { return 0.0; }
    public static double upperbacklineoffsetperpendiular(String variant) { return 0.0; }
    public static double lowerfrontverticallinedepth(String variant) { return 0.343082; }
    public static double lowerfrontlineoffset(String variant) { return -0.0; }
    public static double lowerfrontlineoffsetperpendiular(String variant) { return 0.0; }
    public static double lowerbackverticallinedepth(String variant) { return 0.345674; }
    public static double lowerbacklineoffset(String variant) { return -0.0; }
    public static double lowerbacklineoffsetperpendiular(String variant) { return -0.3384; }
    @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
    public static net.minecraft.util.ResourceLocation textureDisplay(String variant) {
        return net.lepidodendron.entity.render.entity.RenderNeoceratodus.TEXTURE;
    }
    @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
    public static net.minecraft.client.model.ModelBase modelDisplay(String variant) {
        return net.lepidodendron.entity.render.tile.RenderDisplays.modelNeoceratodus;
    }
    public static float getScaler(String variant) {
        return 0.48F;
    }
}
