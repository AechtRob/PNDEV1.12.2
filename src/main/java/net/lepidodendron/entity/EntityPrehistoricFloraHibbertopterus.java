
package net.lepidodendron.entity;

import net.ilexiconn.llibrary.server.animation.AnimationHandler;

import net.ilexiconn.llibrary.client.model.tools.ChainBuffer;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.base.IAdvancementGranter;
import net.lepidodendron.entity.ai.*;
import net.lepidodendron.entity.base.EntityPrehistoricFloraWalkingAmphibianBase;
import net.lepidodendron.entity.util.ITrappableWater;
import net.lepidodendron.util.CustomTrigger;
import net.lepidodendron.util.EggLayingConditions;
import net.lepidodendron.util.ModTriggers;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.commons.lang3.ArrayUtils;

import javax.annotation.Nullable;

public class EntityPrehistoricFloraHibbertopterus extends EntityPrehistoricFloraWalkingAmphibianBase implements ITrappableWater, IAdvancementGranter {

	public BlockPos currentTarget;
	@SideOnly(Side.CLIENT)
	public ChainBuffer chainBuffer;

	public EntityPrehistoricFloraHibbertopterus(World world) {
		super(world);
		setSize(1F, 0.99F);
		minWidth = 0.1F;
		maxWidth = 1.0F;
		maxHeight = 0.99F;
		maxHealthAgeable = 20.0D;
	}

	@Override
	public int getEggType(@Nullable String variantIn) {
		return 46; //eurypterid type
	}

	@Override
	public boolean isSmall() {
		return this.getAgeScale() < 0.4;
	}

	public static String getPeriod() {return "Devonian - Carboniferous";}

	//public static String getHabitat() {return "Amphibious";}

	@Override
	public void playLivingSound() {
	}

	@Override
	public boolean dropsEggs() {
		return false;
	}
	
	@Override
	public boolean laysEggs() {
		return false;
	}

	@Override
	public int getAdultAge() {
		return 48000;
	}

	@Override
	public int WaterDist() {
		int i = (int) LepidodendronConfig.waterHibbertopterus;
		if (i > 16) {i = 16;}
		if (i < 1) {i = 1;}
		return i;
	}

	@Override
	protected float getAISpeedWalkingAmphibian() {
		//System.err.println("Speed Hibbert: " + (float) Math.min(1F, (this.getAgeScale() * 2F)) * 0.15F);

		if (this.getTicks() < 0) {
			return 0.0F; //Is laying eggs
		}
		return (float) Math.min(1F, (this.getAgeScale() * 2F)) * 0.15F;
	}

	@Override
	protected void initEntityAI() {
		tasks.addTask(0, new EntityMateAIAgeableBase(this, 1.0D));
		tasks.addTask(1, new EntityTemptAI(this, 1, false, true, (float) 0.5F));
		tasks.addTask(2, new WalkingAmphibianWander(this, NO_ANIMATION, 0.9, 0));
		tasks.addTask(3, new EntityLookIdleAI(this));
		this.targetTasks.addTask(0, new EatItemsEntityPrehistoricFloraAgeableBaseAI(this, 1));
	}

	@Override
	public String[] getFoodOreDicts() {
		return ArrayUtils.addAll(DietString.FISHFOOD, DietString.ALGAE);
	}

	@Override
	public boolean isAIDisabled() {
		return false;
	}

	@Override
	public EnumCreatureAttribute getCreatureAttribute() {
		return EnumCreatureAttribute.ARTHROPOD;
	}

	@Override
	protected boolean canDespawn() {
		return false;
	}

	@Override
	protected void applyEntityAttributes() {
		super.applyEntityAttributes();
		//this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(15.0D);
		this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.3D);
	}

	@Override
	public net.minecraft.util.SoundEvent getAmbientSound() {
		return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation(""));
	}

	@Override
	public net.minecraft.util.SoundEvent getHurtSound(DamageSource ds) {
		return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation("entity.generic.hurt"));
	}

	@Override
	public net.minecraft.util.SoundEvent getDeathSound() {
		return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation("entity.generic.death"));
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
	public void onEntityUpdate() {
		super.onEntityUpdate();

		//Lay eggs perhaps:
		EggLayingConditions.layWaterBottomEggs(this);
	}

	@Nullable
	protected ResourceLocation getLootTable() {
		 		if (!this.isPFAdult()) {
			return LepidodendronMod.HIBBERTOPTERUS_LOOT_YOUNG;
		}
		return LepidodendronMod.HIBBERTOPTERUS_LOOT;
	}

	@Nullable
	@Override
	public CustomTrigger getModTrigger() {
		return ModTriggers.CLICK_HIBBERTOPTERUS;
	}

    // Taxidermy display
    public static double offsetFloor(String variant) {
        return -0.00477;
    }
    public static double offsetWall(String variant) { return 0.0; }
    public static double upperfrontverticallinedepth(String variant) { return 0.0; }
    public static double upperfrontlineoffset(String variant) { return 0.0; }
    public static double upperfrontlineoffsetperpendiular(String variant) { return 0.0; }
    public static double upperbackverticallinedepth(String variant) { return 0.0; }
    public static double upperbacklineoffset(String variant) { return 0.0; }
    public static double upperbacklineoffsetperpendiular(String variant) { return 0.0; }
    public static double lowerfrontverticallinedepth(String variant) { return 0.0; }
    public static double lowerfrontlineoffset(String variant) { return 0.0; }
    public static double lowerfrontlineoffsetperpendiular(String variant) { return 0.0; }
    public static double lowerbackverticallinedepth(String variant) { return 0.0; }
    public static double lowerbacklineoffset(String variant) { return 0.0; }
    public static double lowerbacklineoffsetperpendiular(String variant) { return 0.0; }
    @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
    public static net.minecraft.util.ResourceLocation textureDisplay(String variant) {
        return net.lepidodendron.entity.render.entity.RenderHibbertopterus.TEXTURE;
    }
    @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
    public static net.minecraft.client.model.ModelBase modelDisplay(String variant) {
        return net.lepidodendron.entity.render.tile.RenderDisplays.modelHibbertopterus;
    }
    public static float getScaler(String variant) {
        return 1.0F;
    }

	@Override
	public void onUpdate() {
		super.onUpdate();
		AnimationHandler.INSTANCE.updateAnimations(this);
	}
}
