
package net.lepidodendron.entity;

import net.lepidodendron.entity.base.IdleAnimation;

import com.google.common.base.Predicate;
import net.ilexiconn.llibrary.client.model.tools.ChainBuffer;
import net.ilexiconn.llibrary.server.animation.Animation;
import net.ilexiconn.llibrary.server.animation.AnimationHandler;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.BlockNest;
import net.lepidodendron.block.base.IAdvancementGranter;
import net.lepidodendron.entity.ai.*;
import net.lepidodendron.entity.base.EntityPrehistoricFloraAgeableFishBase;
import net.lepidodendron.entity.base.EntityPrehistoricFloraFishBase;
import net.lepidodendron.entity.base.EntityPrehistoricFloraLandWadingBase;
import net.lepidodendron.entity.render.entity.RenderSpinosaurus;
import net.lepidodendron.entity.render.tile.RenderDisplays;
import net.lepidodendron.entity.util.ITrappableLand;
import net.lepidodendron.util.CustomTrigger;
import net.lepidodendron.util.ModTriggers;
import net.lepidodendron.world.biome.FishingRodDrops;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.*;
import net.minecraft.block.material.Material;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.commons.lang3.ArrayUtils;

import javax.annotation.Nullable;

public class EntityPrehistoricFloraSpinosaurus extends EntityPrehistoricFloraLandWadingBase implements IAdvancementGranter, ITrappableLand {

	// Jaw strike in ModelSpinosaurus.animFishing (game ticks).
	private static final int FISHING_STRIKE_TICK = 462;

	public BlockPos currentTarget;
	@SideOnly(Side.CLIENT)
	public ChainBuffer tailBuffer;
	public Animation STAND_ANIMATION;
	private int standCooldown = 2000 + getRNG().nextInt(2001);

	public EntityPrehistoricFloraSpinosaurus(World world) {
		super(world);
		setSize(2F, 3.5F);
		minWidth = 0.20F;
		maxWidth = 2F;
		maxHeight = 3.5F;
		maxHealthAgeable = 100.0D;
		STAND_ANIMATION = Animation.create(550);
		if (FMLCommonHandler.instance().getSide().isClient()) {
			tailBuffer = new ChainBuffer();
		}
		this.canWarn = true;
	}

	@Override
	protected float getJumpUpwardsMotion() {
		if (this.isPFAdult()) {
			return 0.6F;
		}
		return super.getJumpUpwardsMotion();
	}

	@Override
	public float getSwimHeight() {
		return this.height * 0.5F;
	}

	@Override
	public void travel(float strafe, float vertical, float forward) {
		// Keep the hips near the surface while swimming. Leave bank jumps and wading alone.
		if (isServerWorld() && !collidedHorizontally && !hasNoGravity()
				&& !isPotionActive(MobEffects.LEVITATION) && isInWater() && isSwimmingInWater()) {
			double swimLine = posY + Math.max(getSwimHeight() - 0.2D, 0.1D);
			BlockPos surface = new BlockPos(posX, swimLine, posZ);
			if (world.isAirBlock(surface)) {
				while (surface.getY() > Math.floor(posY) && world.isAirBlock(surface.down())) {
					surface = surface.down();
				}
				if (world.getBlockState(surface.down()).getMaterial() == Material.WATER) {
					motionY = Math.max(-0.12D, (surface.getY() - swimLine) * 0.25D);
				}
			}
		}
		super.travel(strafe, vertical, forward);
	}

	@Override
	public EnumPushReaction getPushReaction() {
		if (this.getAnimation() == DRINK_ANIMATION) {
			return EnumPushReaction.IGNORE;
		}
		return super.getPushReaction();
	}

	public void writeEntityToNBT(NBTTagCompound compound)
	{
		super.writeEntityToNBT(compound);
		compound.setInteger("standCooldown", this.standCooldown);
	}

	public void readEntityFromNBT(NBTTagCompound compound) {
		super.readEntityFromNBT(compound);
		if (compound.hasKey("standCooldown")) {
			this.standCooldown = compound.getInteger("standCooldown");
		}
	}

	@Override
	public void onEntityUpdate() {
		super.onEntityUpdate();
		//random idle animations
		if ((!this.world.isRemote) && this.getEatTarget() == null && this.getAttackTarget() == null && this.getRevengeTarget() == null
				&& !this.getIsMoving() && this.getAnimation() == NO_ANIMATION && standCooldown == 0 && !this.isInWater()) {
			if (this.getAnimation() == NO_ANIMATION) {
				IdleAnimation.startRest(this, STAND_ANIMATION, mob -> mob.standCooldown = 4000);
			}
			this.standCooldown = 4000;
		}
		if ((!this.world.isRemote) && this.getAnimation() == STAND_ANIMATION && this.getAnimationTick() == STAND_ANIMATION.getDuration() - 1) {
			this.standCooldown = 4000;
			this.setAnimation(NO_ANIMATION);
		}

		if (this.getAnimation() == DRINK_ANIMATION) {
			if (this.getAnimationTick() == FISHING_STRIKE_TICK) {
				if (this.world instanceof WorldServer) {
					Vec3d eventpos = new Vec3d(this.getDrinkingFrom().getX() + 0.5, this.getDrinkingFrom().getY(), this.getDrinkingFrom().getZ() + 0.5);
					for (int j = 0; (float) j < 200F; ++j) {
						float f5 = (this.rand.nextFloat() * 2.0F - 1.0F) * 0.5F;
						float f6 = (this.rand.nextFloat() * 2.0F - 1.0F) * 0.5F;
						((WorldServer) this.world).spawnParticle(EnumParticleTypes.WATER_SPLASH, eventpos.x + f5, eventpos.y, eventpos.z + f6, (int) 1, 0, 0, 0, 0.2, new int[0]);
					}
				}
				this.playSound(this.getSplashSound(), 1.0F, 1.0F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4F);
			}
		}
	}

	@Override
	public float getModelTurnRate() {
		if ((!this.getIsFast()) && (!this.getLaying()) && (!this.isInLove())) {
			return 5F + 15F * (1F - this.getAgeScale());
		}
		return 20.0F;
	}

	@Override
	public int getDrinkLength() {
		return 585;
	}

	@Override
	public int getDrinkCooldown() {
		return 3200;
	}

	@Override
	protected float getAdultFishingReach() {
		return 4.9F;
	}

	@Override
	public int getWalkCycleLength() {
		return 42;
	}

	@Override
	public boolean isWalkFootstep(int tick) {
		return tick == 0 || tick == 23;
	}

	@Override
	public int getRunCycleLength() {
		return 20;
	}

	@Override
	public int getRunFootstepOffset() {
		return 0;
	}

	@Override
	public void onUpdate() {
		super.onUpdate();
		if (world.isRemote && !this.isAIDisabled()) {
			tailBuffer.calculateChainSwingBuffer(swingBufferLimit(120), 10, 5F, this);
		}
	}

//	@Override
//	public int getEatTick() {return 12;}

	@Override
	public int getEggType(@Nullable String variantIn) {
		return 2; //large
	}

	public static String getPeriod() {return "Late Cretaceous";}

	@Override
	public int getEatLength() {
		return 20;
	}

	@Override
	public int getRoarLength() { return 110; } //Warn/threat


	@Override
	public boolean hasNest() {
		return true;
	}

	@Override
	public int getAttackLength() {
		return 23;
	}

	@Override
	public String getTexture() {
		return this.getTexture();
	}

	@Override
	public boolean dropsEggs() {
		return false;
	}

	@Override
	public boolean laysEggs() {
		return true;
	}

	public float getAISpeedLand() {
		float speedBase = 0.66F;
		if (this.getTicks() < 0) {
			return 0.0F; //Is laying eggs
		}
		if (this.getAnimation() == DRINK_ANIMATION || this.getAnimation() == MAKE_NEST_ANIMATION || this.getAnimation() == STAND_ANIMATION) {
			return 0.0F;
		}
		if (this.getIsFast()) {
			speedBase = speedBase * 1.45F;

		}
		return speedBase;
	}

	@Override
	public int getTalkInterval() {
		return 360;
	}

	@Override
	public int getAdultAge() {
		return 128000;
	}

	public AxisAlignedBB getAttackBoundingBox() {
		float size = this.getRenderSizeModifier() * 1.50F * this.getAgeScale();
		return this.getEntityBoundingBox().grow(0.5F + size, 0.2F, 0.5F + size);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public AxisAlignedBB getRenderBoundingBox() {
		if (LepidodendronConfig.renderBigMobsProperly) {
			return this.getEntityBoundingBox().grow(16.0, 12.0, 16.0);
		}
		return this.getEntityBoundingBox();
	}

	@Override
	public float getEyeHeight()
	{
		return Math.max(super.getEyeHeight(), this.height * 0.9F);
	}

	protected void initEntityAI() {
		tasks.addTask(0, new EntityMateAIAgeableBase(this, 1.0D));
		tasks.addTask(1, new EntityTemptAI(this, 1, false, true, (float) this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).getAttributeValue() * 0.33F));
		tasks.addTask(2, new LandEntitySwimmingAI(this, 0.75, false));
		tasks.addTask(3, new AgeableWarnEntity(this, EntityPlayer.class, 4));
		tasks.addTask(4, new AttackAI(this, 1.0D, false, this.getAttackLength()));
		tasks.addTask(5, new LandWanderNestAI(this));
		tasks.addTask(6, new LandWanderFollowParent(this, 1.05D));
		tasks.addTask(7, new LandWanderAvoidDeepWaterAI(this, 0.7D, 40));
		tasks.addTask(8, new EntityWatchClosestAI(this, EntityPrehistoricFloraFishBase.class, 6.0F));
		tasks.addTask(9, new EntityWatchClosestAI(this, EntityPrehistoricFloraAgeableFishBase.class, 8.0F));
		tasks.addTask(10, new EntityWatchClosestAI(this, EntityPlayer.class, 8.0F));
		tasks.addTask(11, new EntityLookIdleAI(this));
		this.targetTasks.addTask(0, new EatItemsEntityPrehistoricFloraAgeableBaseAI(this, 1));
		this.targetTasks.addTask(1, new EntityHurtByTargetSmallerThanMeAI(this, false));
		this.targetTasks.addTask(2, new HuntPlayerAlwaysAI(this, EntityPlayer.class, true, (Predicate<Entity>) entity -> entity instanceof EntityLivingBase));
		this.targetTasks.addTask(3, new HuntForDietEntityPrehistoricFloraAgeableBaseAI(this, EntityLivingBase.class, false, (Predicate<Entity>) entity -> entity instanceof EntityLivingBase, 0.1F, 1.2F, false));
//		this.targetTasks.addTask(3, new HuntAI(this, EntityPlayer.class, true, (Predicate<Entity>) entity -> entity instanceof EntityLivingBase));
//		this.targetTasks.addTask(4, new HuntSmallerThanMeAIAgeable(this, EntityLivingBase.class, true, (Predicate<Entity>) entity -> entity instanceof EntityLivingBase, 0.2));
	}

	@Override
	public String[] getFoodOreDicts() {
		return ArrayUtils.addAll(DietString.FISH);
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
		this.getAttributeMap().registerAttribute(SharedMonsterAttributes.ATTACK_DAMAGE);
		this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(11.0D);
		this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.25D);
		this.getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).setBaseValue(0.8D);
	}

	@Override
	public SoundEvent getAmbientSound() {
		return (SoundEvent) SoundEvent.REGISTRY
				.getObject(new ResourceLocation("lepidodendron:torvosaurus_idle"));
	}

	@Override
	public SoundEvent getRoarSound() {
		return (SoundEvent) SoundEvent.REGISTRY
				.getObject(new ResourceLocation("lepidodendron:torvosaurus_roar"));
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
	    return (SoundEvent) SoundEvent.REGISTRY
	            .getObject(new ResourceLocation("lepidodendron:torvosaurus_hurt"));
	}

	public SoundEvent getDisplaySound() {
		return (SoundEvent) SoundEvent.REGISTRY
				.getObject(new ResourceLocation("lepidodendron:phuwiangvenator_display"));
	}

	@Override
	public SoundEvent getDeathSound() {
	    return (SoundEvent) SoundEvent.REGISTRY
	            .getObject(new ResourceLocation("lepidodendron:torvosaurus_death"));
	}

	@Override
	protected float getSoundVolume() {
		return 1.0F;
	}

	@Override
	public boolean getCanSpawnHere() {
		return this.posY < (double) this.world.getSeaLevel() && this.isInWater();
	}

	@Override
	public Animation[] getAnimations() {
		return new Animation[]{ATTACK_ANIMATION, DRINK_ANIMATION, ROAR_ANIMATION, LAY_ANIMATION, EAT_ANIMATION, NOISE_ANIMATION, HURT_ANIMATION, STAND_ANIMATION, MAKE_NEST_ANIMATION};
	}

	@Override
	public int getNoiseLength() {
		return 60;
	}

	@Nullable
	public Item getFishDrop() {
		ItemStack itemstack = null;
		int tries = 0;
		while (itemstack == null & tries < 64)
		{
			itemstack = FishingRodDrops.executeProcedure(this.world, this.getPosition(), this.world.rand, null, this);
			tries ++;
		}
		if (itemstack == null && world.provider.getDimension() == 0) {
			return Items.FISH;
		} else if (itemstack == null) {
			return null;
		}

		return itemstack.getItem();
	}

	public void playDisplaySound()
	{
		SoundEvent soundevent = this.getDisplaySound();
		if (soundevent != null)
		{
			this.playSound(soundevent, this.getSoundVolume(), this.getSoundPitch());
		}
	}

	@Override
	public void onLivingUpdate() {

		super.onLivingUpdate();
		if (this.standCooldown > 0) {
			this.standCooldown -= rand.nextInt(3) + 1;
		}
		if (this.standCooldown < 0) {
			this.standCooldown = 0;
		}

		if (this.getAnimation() == ATTACK_ANIMATION && this.getAttackTarget() != null) {
			if (this.getAnimationTick() == 9) {
				double d1 = this.posX - this.getAttackTarget().posX;
				double d0;
				for (d0 = this.posZ -  this.getAttackTarget().posZ; d1 * d1 + d0 * d0 < 1.0E-4D; d0 = (Math.random() - Math.random()) * 0.01D)
				{
					d1 = (Math.random() - Math.random()) * 0.01D;
				}
				this.getAttackTarget().knockBack(this, 0.15F, d1, d0);
				this.getAttackTarget().addVelocity(0, 0.115, 0);
				launchAttack();
			}
		}

		if (this.getAnimation() == DRINK_ANIMATION) {
			//fish are generated with this block of code
			if ((!world.isRemote) && this.getAnimationTick() == FISHING_STRIKE_TICK) {
				Item fishDrop = getFishDrop();
				if(fishDrop != null) {
					ItemStack stack = new ItemStack(fishDrop, 1);
					int i = this.rand.nextInt(4);
					boolean fish = false;
					for (int ii = 0; ii < i; ii++) {
						EntityItem entityToSpawn = new EntityItem(world, this.getDrinkingFrom().getX() + 0.5, this.getDrinkingFrom().getY() + 1, this.getDrinkingFrom().getZ() + 0.5, stack);
						entityToSpawn.setPickupDelay(10);
						entityToSpawn.addVelocity((world.rand.nextInt(3) - 1) * 0.05F, (world.rand.nextInt(3) + 1) * 0.05F, (world.rand.nextInt(3) - 1) * 0.05F);
						world.spawnEntity(entityToSpawn);
						fish = true;
					}
					if (fish) {
						world.playSound(null, this.getDrinkingFrom(), SoundEvents.ENTITY_BOBBER_SPLASH, SoundCategory.BLOCKS, 0.5F, 1.0F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.8F);
					}
				}
			}
		}

		AnimationHandler.INSTANCE.updateAnimations(this);

		//System.err.println("Eating: " + this.getEatTarget() + " isFast " + this.getIsFast());

	}

	public static final PropertyDirection FACING = BlockDirectional.FACING;

	public boolean testLay(World world, BlockPos pos) {
		//System.err.println("Testing laying conditions");
		BlockPos posNest = pos;
		if (isLayableNest(world, posNest)) {
			TileEntity te = world.getTileEntity(pos);
			return (((BlockNest.TileEntityNest)te).getStackInSlot(0).isEmpty());
		}
		return false;
	}

	@Override
	public boolean attackEntityAsMob(Entity entity) {
		if (this.getAnimation() == NO_ANIMATION) {
			this.setAnimation(ATTACK_ANIMATION);
			//System.err.println("set attack");
		}
		return false;
	}

	public boolean isDirectPathBetweenPoints(Vec3d vec1, Vec3d vec2) {
		RayTraceResult movingobjectposition = this.world.rayTraceBlocks(vec1, new Vec3d(vec2.x, vec2.y, vec2.z), false, true, false);
		return movingobjectposition == null || movingobjectposition.typeOfHit != RayTraceResult.Type.BLOCK;
	}

	@Nullable
	protected ResourceLocation getLootTable() {
		if (!this.isPFAdult()) {
			return LepidodendronMod.SPINOSAURUS_LOOT_YOUNG;
		}
		return LepidodendronMod.SPINOSAURUS_LOOT;
	}

    //Rendering taxidermy:
    //--------------------
    public static double offsetFloor(@Nullable String variant) {
        return 0.017906;
    }
    public static double offsetWall(@Nullable String variant) {
        return -0.225;
    }
    public static double upperfrontverticallinedepth(@Nullable String variant) {
        return 0;
    }
    public static double upperbackverticallinedepth(@Nullable String variant) {
        return 0.0;
    }
    public static double upperfrontlineoffset(@Nullable String variant) {
        return 0.0;
    }
    public static double upperfrontlineoffsetperpendiular(@Nullable String variant) {        return 0.0;    }
    public static double upperbacklineoffset(@Nullable String variant) {        return 0.0;}
    public static double upperbacklineoffsetperpendiular(@Nullable String variant) {
        return 0.0;
    }
    public static double lowerfrontverticallinedepth(@Nullable String variant) {
        return 0.;
    }
    public static double lowerbackverticallinedepth(@Nullable String variant) {
        return 0;
    }
    public static double lowerfrontlineoffset(@Nullable String variant) {return -0.;}
    public static double lowerfrontlineoffsetperpendiular(@Nullable String variant) {
        return -0.0;
    }
    public static double lowerbacklineoffset(@Nullable String variant) {
        return -0.;
    }
    public static double lowerbacklineoffsetperpendiular(@Nullable String variant) {
        return 0.;
    }
    @SideOnly(Side.CLIENT)
    public static ResourceLocation textureDisplay(@Nullable String variant) { return RenderSpinosaurus.TEXTURE;
    }
    @SideOnly(Side.CLIENT)
    public static ModelBase modelDisplay(@Nullable String variant) {
        return RenderDisplays.modelSpinosaurus;
    }
    public static float getScaler(@Nullable String variant) {
        return RenderSpinosaurus.getScaler();
    }


	@Nullable
	@Override
	public CustomTrigger getModTrigger() {
		return ModTriggers.CLICK_SPINOSAURUS;
	}
	//Rendering taxidermy:
	//--------------------


}
