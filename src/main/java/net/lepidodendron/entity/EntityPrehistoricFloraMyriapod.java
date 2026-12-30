
package net.lepidodendron.entity;

import net.lepidodendron.entity.base.HitboxResize;

import net.ilexiconn.llibrary.client.model.tools.ChainBuffer;
import net.ilexiconn.llibrary.server.animation.Animation;
import net.ilexiconn.llibrary.server.animation.AnimationHandler;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.BlockGlassJar;
import net.lepidodendron.block.base.IAdvancementGranter;
import net.lepidodendron.entity.ai.*;
import net.lepidodendron.entity.base.EntityPrehistoricFloraLandBase;
import net.lepidodendron.entity.model.llibraryextensions.MillipedeBuffer;
import net.lepidodendron.entity.render.entity.RenderMyriapod;
import net.lepidodendron.entity.render.tile.RenderDisplays;
import net.lepidodendron.entity.util.ILayableMoss;
import net.lepidodendron.entity.util.ITrappableAir;
import net.lepidodendron.item.entities.spawneggs.*;
import net.lepidodendron.util.CustomTrigger;
import net.lepidodendron.util.EggLayingConditions;
import net.lepidodendron.util.ModTriggers;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.commons.lang3.ArrayUtils;

import javax.annotation.Nullable;


public class EntityPrehistoricFloraMyriapod extends EntityPrehistoricFloraLandBase implements ITrappableAir, IAdvancementGranter {

	public BlockPos currentTarget;
	@SideOnly(Side.CLIENT)
	public ChainBuffer chainBuffer;
	private int animationTick;
	private Animation animation = NO_ANIMATION;
	public MillipedeBuffer myriapodBuffer;
	public Animation HIDE_ANIMATION;

	private static final float[] PNEUMODESMUS_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] EOARTHROPLEURA_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] LATZELIA_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] CRUSSOLUM_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] VELOCIPEDE_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] FULMENOCURSOR_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] DEVONOBIUS_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] JULIFORM_SIZE = new float[]{0.30F, 0.15F};
	private static final float[] POLYDESMID_SIZE = new float[]{0.30F, 0.15F};

	private static final DataParameter<Integer> INSECT_TYPE = EntityDataManager.<Integer>createKey(EntityPrehistoricFloraMyriapod.class, DataSerializers.VARINT);

	public EntityPrehistoricFloraMyriapod(World world) {
		super(world);
		setSize(0.3F, 0.15F);
		minWidth = 0.3F;
		maxWidth = 0.3F;
		maxHeight = 0.15F;
		maxHealthAgeable = 2D;
		HIDE_ANIMATION = Animation.create(this.hideAnimationLength());
		if (FMLCommonHandler.instance().getSide().isClient()) {
			myriapodBuffer = new MillipedeBuffer();
		}
	}

	public int hideAnimationLength() {
		return 258;
	}

	@Override
	public boolean canJar() {
		return true;
	}

	@Override
	public void onUpdate() {
		super.onUpdate();
		if (world.isRemote && !this.isAIDisabled()) {
			myriapodBuffer.calculateChainSwingBuffer(swingBufferLimit(120), 16, 12.5F, this);
		}
	}

	@Override
	public int getEggType(@Nullable String variantIn) {
		return 20; //insect
	}

	public static String getPeriod() {return "Silurian - Devonian";}

	//public static String getHabitat() {return "Terrestrial";}

	@Override
	public boolean dropsEggs() {
		return false;
	}

	@Override
	public boolean laysEggs() {
		return true;
	}

	@Override
	public int getAdultAge() {
		return 0;
	} //Only adults!

	@Override
	public float getAISpeedLand() {
		if (this.getTicks() < 0) {
			return 0.0F; //Is laying eggs
		}
		if (this.getAnimation() == DRINK_ANIMATION || this.getAnimation() == MAKE_NEST_ANIMATION
				|| this.getAnimation() == HIDE_ANIMATION || this.getAnimation() == GRAZE_ANIMATION) {
			return 0.0F;
		}
		return getCrawlSpeed();
	}

	@Override
	public Animation[] getAnimations() {
		return new Animation[]{HIDE_ANIMATION};
	}

	//This allows us to only allow the hide animation for specific variants
	public boolean canHide() {
		switch (this.getPNType()) {
			case JULIFORM:
				return true;
			case CRUSSOLUM: default:
            case PNEUMODESMUS:
			case LATZELIA:
			case EOARTHROPLEURA:
			case VELOCIPEDE:
			case FULMENOCURSOR:
			case DEVONOBIUS:
			case POLYDESMID:
                return false;
		}
	}

	@Override
	protected void collideWithEntity(Entity entityIn) {
		super.collideWithEntity(entityIn);
		if (this.onGround && (!this.isReallyInWater()) && this.canHide() && this.getAnimation() != HIDE_ANIMATION){
			this.setAnimation(HIDE_ANIMATION);
		}
	}

	protected void onAnimationFinish(Animation animation)
	{}

	protected void initEntityAI() {
		tasks.addTask(0, new EntityMateAIAgeableBase(this, 1));
		tasks.addTask(1, new LandEntitySwimmingAI(this, 0.75, true));
		tasks.addTask(2, new EntityAIWanderAvoidWater(this, 1.0D));
		tasks.addTask(3, new EntityLookIdleAI(this));
		this.targetTasks.addTask(0, new EatItemsEntityPrehistoricFloraAgeableBaseAI(this, 1));
	}

	@Override
	public String[] getFoodOreDicts() {
		if (this.getPNType() == Type.DEVONOBIUS
			|| this.getPNType() == Type.CRUSSOLUM
				|| this.getPNType() == Type.FULMENOCURSOR
				|| this.getPNType() == Type.VELOCIPEDE
				|| this.getPNType() == Type.LATZELIA) {
			return ArrayUtils.addAll(DietString.BUG);
		}
		return ArrayUtils.addAll(DietString.MOSS);
	}

	@Override
	public String[] getFoodOreDictsForVariantInPalaeopedia(@Nullable String variantIn) {
		if (variantIn.equalsIgnoreCase(Type.DEVONOBIUS.name)
				|| variantIn.equalsIgnoreCase(Type.CRUSSOLUM.name)
				|| variantIn.equalsIgnoreCase(Type.FULMENOCURSOR.name)
				|| variantIn.equalsIgnoreCase(Type.VELOCIPEDE.name)
				|| variantIn.equalsIgnoreCase(Type.LATZELIA.name)) {
			return ArrayUtils.addAll(DietString.BUG);
		}
		return getFoodOreDicts();
	}

	@Override
	public boolean isAIDisabled() {
		return false;
	}

	@Override
	public String getTexture() {
		return this.getTexture();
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
		this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(0.8D);
		this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.3D);
	}

	@Override
	public net.minecraft.util.SoundEvent getAmbientSound() {
		return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY
				.getObject(new ResourceLocation("lepidodendron:pneudodesmus_idle"));
	}

	@Override
	public net.minecraft.util.SoundEvent getHurtSound(DamageSource ds) {
		return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY
				.getObject(new ResourceLocation("lepidodendron:pneudodesmus_hurt"));
	}

	@Override
	public net.minecraft.util.SoundEvent getDeathSound() {
		return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY
				.getObject(new ResourceLocation("lepidodendron:pneudodesmus_death"));
	}

	@Override
	protected float getSoundVolume() {
		return 0.5F;
	}

	@Override
	public void onLivingUpdate() {
		float[] hitBox = this.getHitBoxSize();
		this.setSizer(hitBox[0], hitBox[1]);
		super.onLivingUpdate();
		//this.renderYawOffset = this.rotationYaw;

		if (this.isReallyInWater() && this.getAnimation() == HIDE_ANIMATION){
			this.setAnimation(NO_ANIMATION);
		}

		
		//Eat moss!

		if (this.getPNType() != Type.DEVONOBIUS
				&& this.getPNType() != Type.CRUSSOLUM
				&& this.getPNType() != Type.FULMENOCURSOR
				&& this.getPNType() != Type.VELOCIPEDE
				&& this.getPNType() != Type.LATZELIA) {
			BlockPos pos = this.getPosition();
			if (LepidodendronConfig.doGrazeGrief && world.getGameRules().getBoolean("mobGriefing") && this.getWillHunt() && (!world.isRemote)
					&& ((world.getBlockState(pos).getBlock() instanceof ILayableMoss))
			) {
				this.world.destroyBlock(pos, false);
				this.setHealth(this.getHealth() + 0.5F);
			}
		}

		AnimationHandler.INSTANCE.updateAnimations(this);

	}

	public static final PropertyDirection FACING = BlockDirectional.FACING;

	public boolean testLay(World world, BlockPos pos) {
		return EggLayingConditions.testLayMossAndWood(this, world, pos);
	}

	@Override
	public boolean nestBlockMatch(World world, BlockPos pos) {
		return (testLay(world, pos.down()) || testLay(world, pos)) ;
	}


	@Override
	public byte breedPNVariantsMatch() {
		return 1;
	}

	@Override
	public boolean canMateWith(EntityAnimal otherAnimal)
	{
		if (otherAnimal == this)
		{
			return false;
		}
		else if (otherAnimal.getClass() != this.getClass())
		{
			return false;
		}
		else {
			switch (this.breedPNVariantsMatch()) {
				case 0: default:
					break;

				case -1:
					if (((EntityPrehistoricFloraMyriapod)otherAnimal).getPNType() == this.getPNType()) {
						return false;
					}
					break;

				case 1:
					if (((EntityPrehistoricFloraMyriapod)otherAnimal).getPNType() != this.getPNType()) {
						return false;
					}
					break;

			}
		}

		return this.isInLove() && otherAnimal.isInLove();
	}

	@Override
	public boolean hasPNVariants() {
		return true;
	}

	@Nullable
	@Override
	public CustomTrigger getModTrigger() {
		switch (this.getPNType()) {
			case PNEUMODESMUS: default:
				return ModTriggers.CLICK_PNEUMODESMUS;
			case EOARTHROPLEURA:
				return ModTriggers.CLICK_EOARTHROPLEURA;
			case LATZELIA:
				return ModTriggers.CLICK_LATZELIA;
			case CRUSSOLUM:
				return ModTriggers.CLICK_CRUSSOLUM;
			case VELOCIPEDE:
				return ModTriggers.CLICK_VELOCIPEDE;
			case FULMENOCURSOR:
				return ModTriggers.CLICK_FULMENOCURSOR;
			case DEVONOBIUS:
				return ModTriggers.CLICK_DEVONOBIUS;
			case JULIFORM:
				return ModTriggers.CLICK_JULIFORM;
			case POLYDESMID:
				return ModTriggers.CLICK_POLYDESMID;
				
		}
	}

	public enum Type
	{
		PNEUMODESMUS(1, "pneumodesmus"),
		EOARTHROPLEURA(2, "eoarthropleura"),
		LATZELIA(3, "latzelia"),
		CRUSSOLUM(4, "crussolum"),
		VELOCIPEDE(5, "velocipede"),
		FULMENOCURSOR(6, "fulmenocursor"),
		DEVONOBIUS(7, "devonobius"),
		JULIFORM(8, "juliform"),
		POLYDESMID(9, "polydesmid"),
		;

		private final String name;
		private final int metadata;

		Type(int metadataIn, String nameIn)
		{
			this.name = nameIn;
			this.metadata = metadataIn;
		}

		public String getName()
		{
			return this.name;
		}

		public int getMetadata()
		{
			return this.metadata;
		}

		public String toString()
		{
			return this.name;
		}

		public static EntityPrehistoricFloraMyriapod.Type byId(int id)
		{
			if (id < 0 || id >= values().length)
			{
				id = 0;
			}

			return values()[id];
		}

		public static EntityPrehistoricFloraMyriapod.Type getTypeFromString(String nameIn)
		{
			for (int i = 0; i < values().length; ++i)
			{
				if (values()[i].getName().equals(nameIn))
				{
					return values()[i];
				}
			}

			return values()[0];
		}

	}

	public ResourceLocation getFreezeLoot() {
		switch (this.getPNType()) {
			case PNEUMODESMUS: default:
				return LepidodendronMod.PNEUMODESMUS_LOOT_JAR;

			case EOARTHROPLEURA:
				return LepidodendronMod.EOARTHROPLEURA_LOOT_JAR;
			case LATZELIA:
				return LepidodendronMod.LATZELIA_LOOT;
			case CRUSSOLUM:
				return LepidodendronMod.CRUSSOLUM_LOOT;
			case VELOCIPEDE:
				return LepidodendronMod.VELOCIPEDE_LOOT;
			case FULMENOCURSOR:
				return LepidodendronMod.FULMENOCURSOR_LOOT;
			case DEVONOBIUS:
				return LepidodendronMod.DEVONOBIUS_LOOT;
			case JULIFORM:
				return LepidodendronMod.JULIFORM_LOOT;
			case POLYDESMID:
				return LepidodendronMod.POLYDESMID_LOOT;

		}
	}

	public ResourceLocation getStandardLoot() {
		return LepidodendronMod.BUG_LOOT;
	}

	public float getCrawlSpeed() {
		switch (this.getPNType()) {
			case PNEUMODESMUS: default:
				return 0.12f;

			case EOARTHROPLEURA:
				return 0.12f;
			case CRUSSOLUM:
				return 0.18f;
			case LATZELIA:
				return 0.2f;
			case DEVONOBIUS:
				return 0.2f;
			case FULMENOCURSOR:
				return 0.2f;
			case VELOCIPEDE:
				return 0.2f;
			case POLYDESMID:
				return 0.2f;
			case JULIFORM:
				return 0.2f;

		}
	}

	public float[] getHitBoxSize() {
		switch (this.getPNType()) {
			case PNEUMODESMUS: default:
				return PNEUMODESMUS_SIZE;

			case EOARTHROPLEURA:
				return EOARTHROPLEURA_SIZE;

			case LATZELIA:
				return LATZELIA_SIZE;
			case CRUSSOLUM:
				return CRUSSOLUM_SIZE;
			case VELOCIPEDE:
				return VELOCIPEDE_SIZE;
			case FULMENOCURSOR:
				return FULMENOCURSOR_SIZE;
			case DEVONOBIUS:
				return DEVONOBIUS_SIZE;
			case JULIFORM:
				return JULIFORM_SIZE;
			case POLYDESMID:
				return POLYDESMID_SIZE;
				
		}
	}

	@Nullable
	protected ResourceLocation getLootTable() {
		return getStandardLoot();
	}

	@Override
	protected void dropLoot(boolean wasRecentlyHit, int lootingModifier, DamageSource source)
	{
		if (source == BlockGlassJar.BlockCustom.FREEZE) {
			ResourceLocation resourcelocation = getFreezeLoot();
			LootTable loottable = this.world.getLootTableManager().getLootTableFromLocation(resourcelocation);
			LootContext.Builder lootcontext$builder = (new LootContext.Builder((WorldServer)this.world)).withLootedEntity(this).withDamageSource(source);
			for (ItemStack itemstack : loottable.generateLootForPools(this.rand, lootcontext$builder.build()))
			{
				NBTTagCompound variantNBT = new NBTTagCompound();
				variantNBT.setString("PNType", this.getPNType().getName());
				String stringEgg = EntityRegistry.getEntry(this.getClass()).getRegistryName().toString();
				variantNBT.setString("PNDisplaycase", stringEgg);
				itemstack.setTagCompound(variantNBT);
				this.entityDropItem(itemstack, 0.0F);
			}
		}
		else {
			super.dropLoot(wasRecentlyHit, lootingModifier, source);
		}
	}

	@Override
	protected void entityInit() {
		super.entityInit();
		this.dataManager.register(INSECT_TYPE, 0);
	}

	@Override
	public IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData livingdata) {
		livingdata = super.onInitialSpawn(difficulty, livingdata);
		this.setPNType(EntityPrehistoricFloraMyriapod.Type.byId(rand.nextInt(EntityPrehistoricFloraMyriapod.Type.values().length) + 1));
		return livingdata;
	}

	protected void setSizer(float width, float height)
	{
		HitboxResize.resize(this, width, height);
	}

	@Override
	public ItemStack getPickedResult(RayTraceResult target)
	{
		if (target.entityHit instanceof EntityPrehistoricFloraMyriapod) {
			EntityPrehistoricFloraMyriapod palaeodictyoptera = (EntityPrehistoricFloraMyriapod) target.entityHit;
			switch (palaeodictyoptera.getPNType()) {
				case PNEUMODESMUS: default:
					return new ItemStack(ItemSpawnEggMyriapodPneumodesmus.block, 1);

				case EOARTHROPLEURA:
					return new ItemStack(ItemSpawnEggMyriapodEoarthropleura.block, 1);
				case LATZELIA:
					return new ItemStack(ItemSpawnEggMyriapodLatzelia.block, 1);
				case CRUSSOLUM:
					return new ItemStack(ItemSpawnEggMyriapodCrussolum.block, 1);
				case VELOCIPEDE:
					return new ItemStack(ItemSpawnEggMyriapodVelocipede.block, 1);
				case FULMENOCURSOR:
					return new ItemStack(ItemSpawnEggMyriapodFulmenocursor.block, 1);
				case DEVONOBIUS:
					return new ItemStack(ItemSpawnEggMyriapodDevonobius.block, 1);
				case JULIFORM:
					return new ItemStack(ItemSpawnEggMyriapodJuliform.block, 1);
				case POLYDESMID:
					return new ItemStack(ItemSpawnEggMyriapodPolydesmid.block, 1);
					
			}
		}
		return ItemStack.EMPTY;
	}

	@Override
	public String getName() {
		if (this.hasCustomName())
		{
			return this.getCustomNameTag();
		}
		else
		{
			return I18n.translateToLocal("entity.prehistoric_flora_myriapod_" + this.getPNType().getName() + ".name");
		}
	}

	public void writeEntityToNBT(NBTTagCompound compound) {
		super.writeEntityToNBT(compound);
		compound.setString("PNType", this.getPNType().getName());
	}

	public void readEntityFromNBT(NBTTagCompound compound) {
		if (this.world != null) {
			super.readEntityFromNBT(compound);
		}
		if (compound.hasKey("PNType", 8))
		{
			this.setPNType(EntityPrehistoricFloraMyriapod.Type.getTypeFromString(compound.getString("PNType")));
		}
	}

	public void setPNType(EntityPrehistoricFloraMyriapod.Type type)
	{
		this.dataManager.set(INSECT_TYPE, Integer.valueOf(type.ordinal()));
	}

	@Nullable
	public EntityPrehistoricFloraMyriapod.Type getPNType()
	{
		return EntityPrehistoricFloraMyriapod.Type.byId(((Integer)this.dataManager.get(INSECT_TYPE)).intValue());
	}

	@Override
	public String getPNTypeName()
	{
		return this.getPNType().getName();
	}

	//Rendering taxidermy:
	//--------------------
	public static double offsetCaseMagnified(@Nullable String variant) {
		switch (EntityPrehistoricFloraMyriapod.Type.getTypeFromString(variant)) {
			case PNEUMODESMUS:
			default:
				return 1.56855;

			case EOARTHROPLEURA:
				return 1.823;

			case LATZELIA:
				return 0.89944;

			case CRUSSOLUM:
				return 1.09684;

			case VELOCIPEDE:
				return 1.3793;

			case FULMENOCURSOR:
				return 0.99471;

			case DEVONOBIUS:
				return 2.08995;

			case JULIFORM:
				return 1.57719;

			case POLYDESMID:
				return 1.53984;

		}
	}

	public static double offsetCase(@Nullable String variant) {
		switch (EntityPrehistoricFloraMyriapod.Type.getTypeFromString(variant)) {
			case PNEUMODESMUS:
			default:
				return 1.44 * getScaler(variant) + 0.003125;

			case EOARTHROPLEURA:
				return 1.44 * getScaler(variant) + 0.003125;

			case LATZELIA:
				return 1.55502 * getScaler(variant) + 0.003125;

			case CRUSSOLUM:
				return 1.52924 * getScaler(variant) + 0.003125;

			case VELOCIPEDE:
				return 1.48008 * getScaler(variant) + 0.003125;

			case FULMENOCURSOR:
				return 1.44 * getScaler(variant) + 0.003125;

			case DEVONOBIUS:
				return 1.46413 * getScaler(variant) + 0.003125;

			case JULIFORM:
				return 1.44 * getScaler(variant) + 0.003125;

			case POLYDESMID:
				return 1.44822 * getScaler(variant) + 0.003125;

		}
	}

	public static double offsetFloor(@Nullable String variant) {
		if ("eoarthropleura".equalsIgnoreCase(variant)) return -0.12;
		if ("latzelia".equalsIgnoreCase(variant)) return -0.012;
		if ("crussolum".equalsIgnoreCase(variant)) return -0.014;
		return 0.0;
	}
	public static double offsetWall(@Nullable String variant) {
		switch (EntityPrehistoricFloraMyriapod.Type.getTypeFromString(variant)) {
			case PNEUMODESMUS:
			default:
				return 0.0;

			case EOARTHROPLEURA:
				return 0.0;

			case LATZELIA:
				return 0.0;

			case CRUSSOLUM:
				return 0.0;

			case VELOCIPEDE:
				return 0.0;

			case FULMENOCURSOR:
				return 0.0;

			case DEVONOBIUS:
				return 0.0;

			case JULIFORM:
				return 0.0;

			case POLYDESMID:
				return 0.0;

		}
	}

	public static double upperfrontverticallinedepth(@Nullable String variant) {
		return 0.0;
	}
	public static double upperbackverticallinedepth(@Nullable String variant) {
		return 0.0;
	}
	public static double upperfrontlineoffset(@Nullable String variant) {
		return 0.0;
	}
	public static double upperfrontlineoffsetperpendiular(@Nullable String variant) {
		return 0.0;
	}
	public static double upperbacklineoffset(@Nullable String variant) {
		return 0.0;
	}
	public static double upperbacklineoffsetperpendiular(@Nullable String variant) {
		return 0.0;
	}
	public static double lowerfrontverticallinedepth(@Nullable String variant) {
		return 0.0;
	}
	public static double lowerbackverticallinedepth(@Nullable String variant) {
		if ("eoarthropleura".equalsIgnoreCase(variant)) return 0.022349;
		return 0.0;
	}
	public static double lowerfrontlineoffset(@Nullable String variant) {
		return 0.0;
	}
	public static double lowerfrontlineoffsetperpendiular(@Nullable String variant) {
		return 0.0;
	}
	public static double lowerbacklineoffset(@Nullable String variant) {
		return 0.0;
	}
	public static double lowerbacklineoffsetperpendiular(@Nullable String variant) {
		if ("eoarthropleura".equalsIgnoreCase(variant)) return 0.00169;
		return -0.0;
	}
	@SideOnly(Side.CLIENT)
	public static ResourceLocation textureDisplay(@Nullable String variant) {
		switch (EntityPrehistoricFloraMyriapod.Type.getTypeFromString(variant)) {
			case PNEUMODESMUS:
			default:
				return RenderMyriapod.TEXTURE_PNEUMODESMUS;

			case EOARTHROPLEURA:
				return RenderMyriapod.TEXTURE_EOARTHROPLEURA;

			case LATZELIA:
				return RenderMyriapod.TEXTURE_LATZELIA;

			case CRUSSOLUM:
				return RenderMyriapod.TEXTURE_CRUSSOLUM;

			case VELOCIPEDE:
				return RenderMyriapod.TEXTURE_VELOCIPEDE;

			case FULMENOCURSOR:
				return RenderMyriapod.TEXTURE_FULMENOCURSOR;

			case DEVONOBIUS:
				return RenderMyriapod.TEXTURE_DEVONOBIUS;

			case JULIFORM:
				return RenderMyriapod.TEXTURE_JULIFORM;

			case POLYDESMID:
				return RenderMyriapod.TEXTURE_POLYDESMID;

		}
	}
	@SideOnly(Side.CLIENT)
	public static ModelBase modelDisplay(@Nullable String variant) {
		switch (EntityPrehistoricFloraMyriapod.Type.getTypeFromString(variant)) {
			case PNEUMODESMUS:
			default:
				return RenderDisplays.modelPneumodesmus;

			case EOARTHROPLEURA:
				return RenderDisplays.modelEoarthropleura;

			case LATZELIA:
				return RenderDisplays.modelLatzelia;

			case CRUSSOLUM:
				return RenderDisplays.modelCrussolum;

			case VELOCIPEDE:
				return RenderDisplays.modelVelocipede;

			case FULMENOCURSOR:
				return RenderDisplays.modelFulmenocursor;

			case DEVONOBIUS:
				return RenderDisplays.modelDevonobius;

			case JULIFORM:
				return RenderDisplays.modelJuliform;

			case POLYDESMID:
				return RenderDisplays.modelPolydesmid;

		}
	}
	public static float getScaler(@Nullable String variant) {
		return RenderMyriapod.getScaler(EntityPrehistoricFloraMyriapod.Type.getTypeFromString(variant));
	}
	public static float widthSupport(@Nullable String variant) {return 0.012F;}

	public static float getScalerMagnified(@Nullable String variant) {
		switch (EntityPrehistoricFloraMyriapod.Type.getTypeFromString(variant)) {
			case PNEUMODESMUS:
			default:
				return 1.0871F;

			case EOARTHROPLEURA:
				return 1.2638F;

			case LATZELIA:
				return 0.5764F;

			case CRUSSOLUM:
				return 0.7152F;

			case VELOCIPEDE:
				return 0.9298F;

			case FULMENOCURSOR:
				return 0.6886F;

			case DEVONOBIUS:
				return 1.4253F;

			case JULIFORM:
				return 1.0931F;

			case POLYDESMID:
				return 1.0611F;

		}
	}

}