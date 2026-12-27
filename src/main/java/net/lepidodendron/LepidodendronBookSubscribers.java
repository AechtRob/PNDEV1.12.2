package net.lepidodendron;

import net.lepidodendron.block.BlockNest;
import net.lepidodendron.block.base.IAdvancementGranter;
import net.lepidodendron.entity.*;
import net.lepidodendron.entity.base.*;
import net.lepidodendron.entity.boats.PrehistoricFloraSubmarine;
import net.lepidodendron.entity.util.*;
import net.lepidodendron.util.*;
import net.lepidodendron.util.patchouli.PercentageCollected;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;

import java.text.DecimalFormat;
import java.util.Locale;

public class LepidodendronBookSubscribers {

	public static void updatePaleopediaStats(EntityPlayer player) {
		if (player.world.isRemote) {
			return;
		}
		IPaleopediaStatsPrecambrian stats1 = player.getCapability(PaleopediaStatsProviderPrecambrian.PALEOPEDIA_STATS, null);
		stats1.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 0, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats1.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPrecambrian.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsPrecambrianCompleted stats2 = player.getCapability(PaleopediaStatsProviderPrecambrianCompleted.PALEOPEDIA_STATS, null);
		stats2.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 0, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats2.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPrecambrianCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCambrian stats3 = player.getCapability(PaleopediaStatsProviderCambrian.PALEOPEDIA_STATS, null);
		stats3.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 1, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats3.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCambrian.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCambrianCompleted stats4 = player.getCapability(PaleopediaStatsProviderCambrianCompleted.PALEOPEDIA_STATS, null);
		stats4.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 1, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats4.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCambrianCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsOrdovician stats5 = player.getCapability(PaleopediaStatsProviderOrdovician.PALEOPEDIA_STATS, null);
		stats5.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 2, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats5.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderOrdovician.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsOrdovicianCompleted stats6 = player.getCapability(PaleopediaStatsProviderOrdovicianCompleted.PALEOPEDIA_STATS, null);
		stats6.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 2, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats6.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderOrdovicianCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsSilurian stats7 = player.getCapability(PaleopediaStatsProviderSilurian.PALEOPEDIA_STATS, null);
		stats7.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 3, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats7.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderSilurian.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsSilurianCompleted stats8 = player.getCapability(PaleopediaStatsProviderSilurianCompleted.PALEOPEDIA_STATS, null);
		stats8.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 3, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats8.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderSilurianCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsDevonian stats9 = player.getCapability(PaleopediaStatsProviderDevonian.PALEOPEDIA_STATS, null);
		stats9.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 4, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats9.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderDevonian.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsDevonianCompleted stats10 = player.getCapability(PaleopediaStatsProviderDevonianCompleted.PALEOPEDIA_STATS, null);
		stats10.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 4, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats10.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderDevonianCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCarboniferous stats11 = player.getCapability(PaleopediaStatsProviderCarboniferous.PALEOPEDIA_STATS, null);
		stats11.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 5, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats11.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCarboniferous.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCarboniferousCompleted stats12 = player.getCapability(PaleopediaStatsProviderCarboniferousCompleted.PALEOPEDIA_STATS, null);
		stats12.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 5, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats12.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCarboniferousCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsPermian stats13 = player.getCapability(PaleopediaStatsProviderPermian.PALEOPEDIA_STATS, null);
		stats13.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 6, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats13.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPermian.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsPermianCompleted stats14 = player.getCapability(PaleopediaStatsProviderPermianCompleted.PALEOPEDIA_STATS, null);
		stats14.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 6, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats14.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPermianCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsTriassic stats15 = player.getCapability(PaleopediaStatsProviderTriassic.PALEOPEDIA_STATS, null);
		stats15.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 7, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats15.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderTriassic.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsTriassicCompleted stats16 = player.getCapability(PaleopediaStatsProviderTriassicCompleted.PALEOPEDIA_STATS, null);
		stats16.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 7, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats16.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderTriassicCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsJurassic stats17 = player.getCapability(PaleopediaStatsProviderJurassic.PALEOPEDIA_STATS, null);
		stats17.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 8, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats17.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderJurassic.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsJurassicCompleted stats18 = player.getCapability(PaleopediaStatsProviderJurassicCompleted.PALEOPEDIA_STATS, null);
		stats18.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 8, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats18.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderJurassicCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCretaceousEarly stats19 = player.getCapability(PaleopediaStatsProviderCretaceousEarly.PALEOPEDIA_STATS, null);
		stats19.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 9, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats19.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCretaceousEarly.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCretaceousEarlyCompleted stats20 = player.getCapability(PaleopediaStatsProviderCretaceousEarlyCompleted.PALEOPEDIA_STATS, null);
		stats20.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 9, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats20.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCretaceousEarlyCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCretaceousLate stats21 = player.getCapability(PaleopediaStatsProviderCretaceousLate.PALEOPEDIA_STATS, null);
		stats21.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 10, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats21.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCretaceousLate.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsCretaceousLateCompleted stats22 = player.getCapability(PaleopediaStatsProviderCretaceousLateCompleted.PALEOPEDIA_STATS, null);
		stats22.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 10, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats22.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderCretaceousLateCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsPaleogene stats23 = player.getCapability(PaleopediaStatsProviderPaleogene.PALEOPEDIA_STATS, null);
		stats23.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 11, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats23.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPaleogene.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsPaleogeneCompleted stats24 = player.getCapability(PaleopediaStatsProviderPaleogeneCompleted.PALEOPEDIA_STATS, null);
		stats24.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 11, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats24.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPaleogeneCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsNeogene stats25 = player.getCapability(PaleopediaStatsProviderNeogene.PALEOPEDIA_STATS, null);
		stats25.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 12, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats25.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderNeogene.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsNeogeneCompleted stats26 = player.getCapability(PaleopediaStatsProviderNeogeneCompleted.PALEOPEDIA_STATS, null);
		stats26.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 12, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats26.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderNeogeneCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsPleistocene stats27 = player.getCapability(PaleopediaStatsProviderPleistocene.PALEOPEDIA_STATS, null);
		stats27.setStats(PercentageCollected.getPercentagePerDimensionTotal(player, 13, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats27.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPleistocene.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}
		IPaleopediaStatsPleistoceneCompleted stats28 = player.getCapability(PaleopediaStatsProviderPleistoceneCompleted.PALEOPEDIA_STATS, null);
		stats28.setStats(PercentageCollected.getPercentagePerDimensionAchieved(player, 13, false));
		if (player instanceof EntityPlayerMP) {
			float statsFloat = stats28.getStats();
			LepidodendronMod.PACKET_HANDLER.sendTo(new PaleopediaStatsProviderPleistoceneCompleted.StatsPacket(statsFloat), (EntityPlayerMP)player);
		}

	}
	
	@SubscribeEvent //If we grant an advancement, check if we have just completed a Dimension:
	public void onGiveAdvancement(AdvancementEvent event) {
		if (event.getEntityPlayer().getEntityWorld().isRemote) {
			return;
		}
		AdvancementManager mgr = null;
		if (event.getEntityPlayer().getEntityWorld() instanceof WorldServer) {
			mgr = ((WorldServer)event.getEntityPlayer().getEntityWorld()).getAdvancementManager();
		}
		if (mgr == null) {
			return;
		}
		if (event.getAdvancement().getParent() != null) {
			if ((!event.getAdvancement().getParent().getId().toString().equalsIgnoreCase("lepidodendron:pf_base_adv_knowledge"))
				&& (!event.getAdvancement().getParent().getId().toString().equalsIgnoreCase("lepidodendron:pf_base_adv"))) {
				return;
			}
		}

		updatePaleopediaStats(event.getEntityPlayer());

		if (event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_precambrian")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_cambrian")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_ordovician")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_silurian")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_devonian")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_carboniferous")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_permian")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_triassic")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_jurassic")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_cretaceous_early")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_cretaceous_late")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_paleogene")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_neogene")
				|| event.getAdvancement().getId().toString().equalsIgnoreCase("lepidodendron:pf_adv_complete_pleistocene")) {
			//Avoid getting stuck in a loop!
			//But do play the sound for these:
			for (EntityPlayer player : event.getEntityPlayer().getEntityWorld().playerEntities) {
				player.getEntityWorld().playSound(null, player.getPosition().getX(), player.getPosition().getY(), player.getPosition().getZ(), BlockSounds.EXPERT_ADVANCEMENT, SoundCategory.MASTER, 1.0F, 1.0F);
			}
			return;
		}

		if (event.getEntityPlayer() instanceof EntityPlayerMP && event.getEntityPlayer().world instanceof WorldServer) {
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
					.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_precambrian"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 0, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_PRECAMBRIAN.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_cambrian"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 1, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_CAMBRIAN.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_ordovician"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 2, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_ORDOVICIAN.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_silurian"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 3, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_SILURIAN.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_devonian"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 4, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_DEVONIAN.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_carboniferous"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 5, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_CARBONIFEROUS.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_permian"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 6, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_PERMIAN.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_triassic"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 7, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_TRIASSIC.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_jurassic"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 8, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						ModTriggers.COMPLETE_JURASSIC.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_cretaceous_early"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 9, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						//ModTriggers.COMPLETE_CRETACEOUS_EARLY.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_cretaceous_late"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 10, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						//ModTriggers.COMPLETE_CRETACEOUS_LATE.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_paleogene"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 11, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						//ModTriggers.COMPLETE_PALEOGENE.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_neogene"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 12, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						//ModTriggers.COMPLETE_NEOGENE.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
			if (!((EntityPlayerMP) event.getEntityPlayer()).getAdvancements()
					.getProgress(((WorldServer) event.getEntityPlayer().world).getAdvancementManager()
							.getAdvancement(new ResourceLocation("lepidodendron:pf_adv_complete_pleistocene"))).isDone()) {
				if (PercentageCollected.getPercentagePerDimension(event.getEntityPlayer(), 13, true).equalsIgnoreCase("true")) {
					if (event.getEntityPlayer() instanceof EntityPlayerMP) {
						//ModTriggers.COMPLETE_PLEISTOCENE.trigger((EntityPlayerMP) event.getEntityPlayer());
					}
				}
			}
		}

	}

	protected RayTraceResult rayTrace(World worldIn, EntityPlayer playerIn, boolean useLiquids)
	{
		float f = playerIn.rotationPitch;
		float f1 = playerIn.rotationYaw;
		double d0 = playerIn.posX;
		double d1 = playerIn.posY + (double)playerIn.getEyeHeight();
		double d2 = playerIn.posZ;
		Vec3d vec3d = new Vec3d(d0, d1, d2);
		float f2 = MathHelper.cos(-f1 * 0.017453292F - (float)Math.PI);
		float f3 = MathHelper.sin(-f1 * 0.017453292F - (float)Math.PI);
		float f4 = -MathHelper.cos(-f * 0.017453292F);
		float f5 = MathHelper.sin(-f * 0.017453292F);
		float f6 = f3 * f4;
		float f7 = f2 * f4;
		double d3 = playerIn.getEntityAttribute(EntityPlayer.REACH_DISTANCE).getAttributeValue();
		Vec3d vec3d1 = vec3d.add((double)f6 * d3, (double)f5 * d3, (double)f7 * d3);
		return worldIn.rayTraceBlocks(vec3d, vec3d1, useLiquids, !useLiquids, false);
	}

	protected RayTraceResult RayTraceResultFromSubmarine(World worldIn, EntityPlayer playerIn, Entity submarine, boolean useLiquids)
	{
		float f = playerIn.rotationPitch;
		float f1 = playerIn.rotationYaw;
		double d0 = submarine.posX;
		double d1 = submarine.posY + (double)playerIn.getEyeHeight();
		double d2 = submarine.posZ;
		Vec3d vec3d = new Vec3d(d0, d1, d2);
		float f2 = MathHelper.cos(-f1 * 0.017453292F - (float)Math.PI);
		float f3 = MathHelper.sin(-f1 * 0.017453292F - (float)Math.PI);
		float f4 = -MathHelper.cos(-f * 0.017453292F);
		float f5 = MathHelper.sin(-f * 0.017453292F);
		float f6 = f3 * f4;
		float f7 = f2 * f4;
		double d3 = 8.0D; //reach distance changed from 5 to 8
		Vec3d vec3d1 = vec3d.add((double)f6 * d3, (double)f5 * d3, (double)f7 * d3);
		return worldIn.rayTraceBlocks(vec3d, vec3d1, useLiquids, !useLiquids, false);
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public void onUseBook2(PlayerInteractEvent.RightClickItem event) {
		if (!event.getItemStack().getItem().getRegistryName().toString().equalsIgnoreCase("patchouli:guide_book")) {
			return;
		}
		if (event.getItemStack().getTagCompound() != null) {
			if (!event.getItemStack().getTagCompound().toString().contains("lepidodendron:paleopedia")) {
				return;
			}
			event.setCanceled(true);
			return;
		}
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public void onUseBook(PlayerInteractEvent.RightClickBlock event) {

		// click on blocks:
		if (!event.getItemStack().getItem().getRegistryName().toString().equalsIgnoreCase("patchouli:guide_book")) {
			return;
		}
		if (event.getItemStack().getTagCompound() != null) {
			if (!event.getItemStack().getTagCompound().toString().contains("lepidodendron:paleopedia")) {
				return;
			}
			if (event.getEntityPlayer().isSneaking()) {
				return;
			}
			processBlockInteraction(event, event.getPos());
		}
	}

	private void processBlockInteraction(PlayerInteractEvent event, BlockPos pos) {
		World world = event.getWorld();
		EntityPlayer player = event.getEntityPlayer();
		IBlockState state = world.getBlockState(pos);
		Block target = state.getBlock();

		boolean grantsAdvancement = target instanceof IAdvancementGranter;
		CustomTrigger override = null;
		if (!grantsAdvancement && target != BlockNest.block) {
			override = getVanillaPlantTrigger(state);
			if (override == null) {
				override = getVanillaPlantTrigger(target.getPickBlock(state, new RayTraceResult(player), world, pos, player));
			}
		}

		// Minecraft swings automatically for successful block clicks, but not entity clicks.
		boolean canSwipe = target == BlockNest.block || grantsAdvancement || override != null;
		if (canSwipe && event instanceof PlayerInteractEvent.EntityInteract) {
			// The submarine ray trace reached a block through an entity interaction.
			player.swingArm(event.getHand());
		}
		event.setCancellationResult(canSwipe ? EnumActionResult.SUCCESS : EnumActionResult.FAIL);
		event.setCanceled(true);

		if (player instanceof EntityPlayerMP) {
			if (grantsAdvancement) {
				triggerAdvancement((IAdvancementGranter) target, (EntityPlayerMP) player);
			} else if (override != null) {
				override.trigger((EntityPlayerMP) player);
			}
		}
		if (target == BlockNest.block) {
			deliverStatsNest(world, pos, player);
		}
	}

	// Crops, pods and stems can pick a different item from the block being studied.
	private static CustomTrigger getVanillaPlantTrigger(IBlockState state) {
		Block block = state.getBlock();
		if (block == Blocks.RED_FLOWER) {
			switch (block.getMetaFromState(state)) {
				case 0: return ModTriggers.CLICK_POPPY;
				case 1: return ModTriggers.CLICK_BLUE_ORCHID;
				case 2: return ModTriggers.CLICK_ALLIUM;
				case 3: return ModTriggers.CLICK_AZURE_BLUET;
				case 4:
				case 5:
				case 6:
				case 7: return ModTriggers.CLICK_TULIP;
				case 8: return ModTriggers.CLICK_OXEYE_DAISY;
				default: return null;
			}
		}
		if (block == Blocks.YELLOW_FLOWER) return ModTriggers.CLICK_DANDELION;
		if (block == Blocks.CACTUS) return ModTriggers.CLICK_CACTUS;
		if (block == Blocks.WATERLILY) return ModTriggers.CLICK_LILY_PAD;
		if (block == Blocks.REEDS) return ModTriggers.CLICK_SUGAR_CANE;
		if (block == Blocks.VINE) return ModTriggers.CLICK_VINE;
		if (block == Blocks.WHEAT) return ModTriggers.CLICK_WHEAT;
		if (block == Blocks.CARROTS) return ModTriggers.CLICK_CARROT;
		if (block == Blocks.POTATOES) return ModTriggers.CLICK_POTATO;
		if (block == Blocks.BEETROOTS) return ModTriggers.CLICK_BEETROOT;
		if (block == Blocks.PUMPKIN || block == Blocks.PUMPKIN_STEM) return ModTriggers.CLICK_PUMPKIN;
		if (block == Blocks.MELON_BLOCK || block == Blocks.MELON_STEM) return ModTriggers.CLICK_MELON;
		if (block == Blocks.COCOA) return ModTriggers.CLICK_COCOA;
		if (block == Blocks.BROWN_MUSHROOM || block == Blocks.BROWN_MUSHROOM_BLOCK) return ModTriggers.CLICK_BROWN_MUSHROOM;
		if (block == Blocks.RED_MUSHROOM || block == Blocks.RED_MUSHROOM_BLOCK) return ModTriggers.CLICK_RED_MUSHROOM;
		if (block == Blocks.NETHER_WART) return ModTriggers.CLICK_NETHER_WART;
		if (block == Blocks.CHORUS_PLANT) return ModTriggers.CLICK_CHORUS_PLANT;
		return null;
	}

	private static CustomTrigger getVanillaPlantTrigger(ItemStack picked) {
		if (picked.isEmpty()) return null;
		if (matchesPlant(picked, "acacia_sapling")) return ModTriggers.CLICK_ACACIA;
		if (matchesPlant(picked, "dark_oak_sapling")) return ModTriggers.CLICK_DARK_OAK;
		if (matchesPlant(picked, "oak_sapling")) return ModTriggers.CLICK_OAK;
		if (matchesPlant(picked, "spruce_sapling")) return ModTriggers.CLICK_SPRUCE;
		if (matchesPlant(picked, "birch_sapling")) return ModTriggers.CLICK_BIRCH;
		if (matchesPlant(picked, "jungle_sapling")) return ModTriggers.CLICK_JUNGLE;
		if (matchesPlant(picked, "rose")) return ModTriggers.CLICK_ROSE;
		if (matchesPlant(picked, "peony")) return ModTriggers.CLICK_PEONY;
		if (matchesPlant(picked, "lilac")) return ModTriggers.CLICK_LILAC;
		if (matchesPlant(picked, "sunflower")) return ModTriggers.CLICK_SUNFLOWER;
		if (matchesPlant(picked, "small_grass") || matchesPlant(picked, "large_grass")) return ModTriggers.CLICK_GRASS;
		if (matchesPlant(picked, "small_fern") || matchesPlant(picked, "large_fern")) return ModTriggers.CLICK_FERN;
		return null;
	}

	private static boolean matchesPlant(ItemStack picked, String name) {
		return OreDictionary.containsMatch(false, OreDictionary.getOres("plantdnaPNminecraft:" + name), picked);
	}

	public void deliverStatsEntity(PlayerInteractEvent.EntityInteract event) {
		deliverStatsEntity(event, event.getTarget());
	}

	private void deliverStatsEntity(PlayerInteractEvent event, Entity target) {
		String agePercent = "";
		double maxHealth = 0;
		double actualHealth = 0;
		String nestString = "";

		DecimalFormat df = new DecimalFormat("###.#");
		if (target instanceof EntityPrehistoricFloraAgeableBase) {
			agePercent = df.format(Math.floor(((EntityPrehistoricFloraAgeableBase)target).getAgeScale() * 100F)) + "%";
		}
		else {
			agePercent = "100%";
		}
		if (target instanceof EntityLivingBase) {
			maxHealth = ((EntityLivingBase) target).getMaxHealth();
			actualHealth = ((EntityLivingBase) target).getHealth();
		}
		nestString = getNestString(target, true);

		if (event.getWorld().isRemote) {
			event.getEntityPlayer().sendMessage(new TextComponentString(target.getName() + " aged: " + agePercent + " health: " + df.format(actualHealth) + "/" + df.format(maxHealth) + " (" + Math.ceil((actualHealth/maxHealth) * 100) + "%)" + nestString));
		}
	}

	public static String getHomingString(Entity entity, boolean click) {

		String homingString = "";

		if (entity instanceof EntityPrehistoricFloraLandBase) {
			if (((EntityPrehistoricFloraLandBase) entity).homesToNest()) {
				homingString = "Returns to its nest at certain times.";
			}
		}
		return homingString;
	}

	public static String getNestString(Entity entity, boolean click) {

		String nestString = "";
		BlockPos nestPos = null;
		// These drops come from the mating AI and burrow respectively, outside the generic egg logic.
		if (entity instanceof EntityPrehistoricFloraSelkirkia) {
			nestString = " drops egg items after mating";
		}
		else if (entity instanceof EntityPrehistoricFloraWebsteroprion) {
			nestString = " can drop egg items when its burrow is broken";
		}
		else if (entity instanceof EntityPrehistoricFloraScorpion
				|| entity instanceof EntityPrehistoricFloraEramoscorpius
				|| entity instanceof EntityPrehistoricFloraPraearcturus) {
			nestString = " carries eggs";
		}
		else if (entity instanceof EntityPrehistoricFloraLandBase) {
			if (((EntityPrehistoricFloraLandBase) entity).createPFChild(((EntityPrehistoricFloraLandBase) entity)) != null) {
				nestString = " gives birth to live young";
			}
			else if (((EntityPrehistoricFloraLandBase) entity).hasNest()
					|| ((EntityPrehistoricFloraLandBase) entity).isNestMound()) {
				if (((EntityPrehistoricFloraLandBase) entity).isNestMound()) {
					nestString = " lays eggs into mounds in blocks";
				}
				else if (((EntityPrehistoricFloraLandBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else {
					if (click) {
						nestPos = ((EntityPrehistoricFloraLandBase) entity).getNestLocation();
						if (nestPos != null
								&& ((EntityPrehistoricFloraLandBase) entity).hasNest()
								&& !((EntityPrehistoricFloraLandBase) entity).isNestMound()) {
							nestString = " has nest at " + nestPos.getX() + " " + nestPos.getY() + " " + nestPos.getZ();
						} else {
							nestString = " with no known nest";
						}
					}
					else {
						if (((EntityPrehistoricFloraLandBase) entity).placesNest()
							&& (!((EntityPrehistoricFloraLandBase) entity).isNestMound())) {
							nestString = " if it has no nest, places a new nest along with its eggs when it lays";
						}
						else {
							nestString = " requires a nest to lay into";
						}
					}
				}
			}
			else if (((EntityPrehistoricFloraLandBase) entity).dropsEggs()) {
				nestString = " drops egg items";
			}
			else if (((EntityPrehistoricFloraLandBase) entity).laysEggs()) {
				if (((EntityPrehistoricFloraLandBase) entity).noMossEggs()) {
					nestString = " lays eggs into rotten wood";
				}
				else {
					nestString = " lays eggs into mosses, selaginella and rotten wood";
				}
			}
			else if (((EntityPrehistoricFloraLandBase) entity).isNestMound()) {
				nestString = " lays eggs into mounds in blocks";
			}
			else {
				nestString = " lays eggs in water";
			}
			if (((EntityPrehistoricFloraLandBase) entity).breedPNVariantsMatch() == -1) {
				nestString = nestString + ". Requires male-female to breed.";
			}
		}
		else {
			if (entity instanceof EntityPrehistoricFloraAgeableBase) {
				if (((EntityPrehistoricFloraAgeableBase) entity).createPFChild(((EntityPrehistoricFloraAgeableBase) entity)) != null) {
					nestString = " gives birth to live young";
				}
				else if (((EntityPrehistoricFloraAgeableBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else if (((EntityPrehistoricFloraAgeableBase) entity).isNestMound()) {
					nestString = " lays eggs into mounds in blocks";
				}
				else if (((EntityPrehistoricFloraAgeableBase) entity).hasNest()) {
					if (((EntityPrehistoricFloraAgeableBase) entity).placesNest()
							&& (!((EntityPrehistoricFloraAgeableBase) entity).isNestMound())) {
						nestString = " if it has no nest, places a new nest along with its eggs when it lays";
					}
					else {
						nestString = " requires a nest to lay into";
					}
				}
				else {
					nestString = " lays eggs in water";
				}
				if (((EntityPrehistoricFloraAgeableBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
			else if (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase) {
				if (((EntityPrehistoricFloraTrilobiteBottomBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else {
					nestString = " lays eggs in water";
				}
				if (((EntityPrehistoricFloraTrilobiteBottomBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
			else if (entity instanceof EntityPrehistoricFloraTrilobiteSwimBase) {
				if (((EntityPrehistoricFloraTrilobiteSwimBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else {
					nestString = " lays eggs in water";
				}
				if (((EntityPrehistoricFloraTrilobiteSwimBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
			else if (entity instanceof EntityPrehistoricFloraCrawlingFlyingInsectBase) {
				if (((EntityPrehistoricFloraCrawlingFlyingInsectBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else {
					nestString = " lays eggs into mosses, selaginella and rotten wood";
				}
				if (((EntityPrehistoricFloraCrawlingFlyingInsectBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
			else if (entity instanceof EntityPrehistoricFloraFishBase) {
				if (((EntityPrehistoricFloraFishBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else {
					nestString = " lays eggs in water";
				}
				if (((EntityPrehistoricFloraFishBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
			else if (entity instanceof EntityPrehistoricFloraInsectFlyingBase) {
				if (((EntityPrehistoricFloraInsectFlyingBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else if (!((EntityPrehistoricFloraInsectFlyingBase) entity).laysInBlock()) {
					nestString = " lays eggs in water";
				}
				else {
					nestString = " lays eggs into mosses, selaginella and rotten wood";
				}
				if (((EntityPrehistoricFloraInsectFlyingBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
			else if (entity instanceof EntityPrehistoricFloraJellyfishBase) {
				if (((EntityPrehistoricFloraJellyfishBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else {
					nestString = " lays eggs in water";
				}
				if (((EntityPrehistoricFloraJellyfishBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
			else if (entity instanceof EntityPrehistoricFloraSlitheringWaterBase) {
				if (((EntityPrehistoricFloraSlitheringWaterBase) entity).createPFChild(((EntityPrehistoricFloraSlitheringWaterBase) entity)) != null) {
					nestString = " gives birth to live young";
				}
				else if (((EntityPrehistoricFloraSlitheringWaterBase) entity).dropsEggs()) {
					nestString = " drops egg items";
				}
				else {
					nestString = " lays eggs in water";
				}
				if (((EntityPrehistoricFloraSlitheringWaterBase) entity).breedPNVariantsMatch() == -1) {
					nestString = nestString + ". Requires male-female to breed.";
				}
			}
		}
		if (!click) {
			nestString = nestString.trim();
			nestString = nestString.substring(0, 1).toUpperCase(Locale.ROOT) + nestString.substring(1);
		}
		return nestString;
	}

	public void deliverStatsNest(World world, BlockPos pos, EntityPlayer player) {
		String nestOwner = "nobody";
		IBlockState state = world.getBlockState(pos);
		Block target = state.getBlock();
		if (target == BlockNest.block) {
			String nestType = "";
			TileEntity tileEntity = world.getTileEntity(pos);
			if (tileEntity != null) {
				if (tileEntity.getTileData().hasKey("creature")) {
					nestType = tileEntity.getTileData().getString("creature");
				}
			}

			if (!nestType.equals("")) {
				//Get the mob:
				nestType = nestType.replace("lepidodendron:", "");
				nestOwner = I18n.translateToLocal("entity." + nestType + ".name").trim();
			}
			else {
				nestOwner = "nobody";
			}
		}
		else {
			nestOwner = "nobody";
		}
		if (world.isRemote) {
			player.sendMessage(new TextComponentString("Nest belonging to " + nestOwner));
		}
	}

	@SubscribeEvent
	public void onUseBook(PlayerInteractEvent.EntityInteract event) {
		useBookOnEntity(event, event.getTarget());
	}

	@SubscribeEvent
	public void onUseBookOnDragon(PlayerInteractEvent.EntityInteractSpecific event) {
		// Forge sends precise hits before the general interaction.
		Entity target = resolveDragonPart(event.getTarget());
		if (target instanceof EntityDragon) {
			useBookOnEntity(event, target);
		}
	}

	private static Entity resolveDragonPart(Entity target) {
		if (target instanceof MultiPartEntityPart && ((MultiPartEntityPart) target).parent instanceof EntityDragon) {
			return (EntityDragon) ((MultiPartEntityPart) target).parent;
		}
		return target;
	}

	private void useBookOnEntity(PlayerInteractEvent event, Entity entityClicked) {
		if (!event.getItemStack().getItem().getRegistryName().toString().equalsIgnoreCase("patchouli:guide_book")) {
			return;
		}
		if (event.getItemStack().getTagCompound() != null) {
			if (!event.getItemStack().getTagCompound().toString().contains("lepidodendron:paleopedia")) {
				return;
			}

			if (entityClicked != null && entityClicked instanceof PrehistoricFloraSubmarine) {
				PrehistoricFloraSubmarine entityBoat = (PrehistoricFloraSubmarine) entityClicked;
				if (event.getEntityPlayer().isRiding()) {
					if (event.getEntityPlayer().getRidingEntity() == entityBoat) {
						//We are clicking from inside a submarine:
						//Raytrace to see what we are looking at!
						RayTraceResult raytraceresult = this.RayTraceResultFromSubmarine(event.getWorld(), event.getEntityPlayer(), entityBoat, true);
						if (raytraceresult != null) {
							if (raytraceresult.typeOfHit == RayTraceResult.Type.ENTITY) {
								entityClicked = raytraceresult.entityHit;
							}
							else if (raytraceresult.typeOfHit == RayTraceResult.Type.BLOCK) {
								processBlockInteraction(event, raytraceresult.getBlockPos());
								return;
							}
						}

					}
				}
			}

			// Resolve the actual target before checking its advancement, including submarine clicks.
			entityClicked = resolveDragonPart(entityClicked);
			EntityPlayer player = event.getEntityPlayer();
			if (entityClicked instanceof IAdvancementGranter) {
				if (player instanceof EntityPlayerMP) {
					triggerAdvancement((IAdvancementGranter) entityClicked, (EntityPlayerMP) player);
				}
			} else {
				CustomTrigger trigger = getVanillaMobTrigger(entityClicked);
				if (trigger == null) {
					return;
				}
				if (player instanceof EntityPlayerMP) {
					trigger.trigger((EntityPlayerMP) player);
				}
			}
			player.swingArm(event.getHand());
			deliverStatsEntity(event, entityClicked);
			event.setCancellationResult(EnumActionResult.SUCCESS);
			event.setCanceled(true);
		}
	}

	private static CustomTrigger getVanillaMobTrigger(Entity target) {
		// Preserve the existing golem and Wither checks, including subclasses.
		if (target instanceof EntitySnowman) return ModTriggers.CLICK_SNOW_GOLEM;
		if (target instanceof EntityIronGolem) return ModTriggers.CLICK_IRON_GOLEM;
		if (target instanceof EntityWither) return ModTriggers.CLICK_WITHER;
		if (target instanceof EntityDragon) return ModTriggers.CLICK_ENDER_DRAGON;

		// Match exact registry IDs so subclasses such as husks and cave spiders get their own entries.
		ResourceLocation id = target == null ? null : EntityList.getKey(target);
		if (id == null || !"minecraft".equals(id.getNamespace())) return null;
		switch (id.getPath()) {
			case "bat": return ModTriggers.CLICK_BAT;
			case "blaze": return ModTriggers.CLICK_BLAZE;
			case "cave_spider": return ModTriggers.CLICK_CAVE_SPIDER;
			case "chicken": return ModTriggers.CLICK_CHICKEN;
			case "cow": return ModTriggers.CLICK_COW;
			case "creeper": return ModTriggers.CLICK_CREEPER;
			case "donkey": return ModTriggers.CLICK_DONKEY;
			case "elder_guardian": return ModTriggers.CLICK_ELDER_GUARDIAN;
			case "enderman": return ModTriggers.CLICK_ENDERMAN;
			case "endermite": return ModTriggers.CLICK_ENDERMITE;
			case "evocation_illager": return ModTriggers.CLICK_EVOCATION_ILLAGER;
			case "ghast": return ModTriggers.CLICK_GHAST;
			case "giant": return ModTriggers.CLICK_GIANT;
			case "guardian": return ModTriggers.CLICK_GUARDIAN;
			case "horse": return ModTriggers.CLICK_HORSE;
			case "husk": return ModTriggers.CLICK_HUSK;
			case "illusion_illager": return ModTriggers.CLICK_ILLUSION_ILLAGER;
			case "llama": return ModTriggers.CLICK_LLAMA;
			case "magma_cube": return ModTriggers.CLICK_MAGMA_CUBE;
			case "mooshroom": return ModTriggers.CLICK_MOOSHROOM;
			case "mule": return ModTriggers.CLICK_MULE;
			case "ocelot": return ModTriggers.CLICK_OCELOT;
			case "parrot": return ModTriggers.CLICK_PARROT;
			case "pig": return ModTriggers.CLICK_PIG;
			case "polar_bear": return ModTriggers.CLICK_POLAR_BEAR;
			case "rabbit": return ModTriggers.CLICK_RABBIT;
			case "sheep": return ModTriggers.CLICK_SHEEP;
			case "shulker": return ModTriggers.CLICK_SHULKER;
			case "silverfish": return ModTriggers.CLICK_SILVERFISH;
			case "skeleton": return ModTriggers.CLICK_SKELETON;
			case "skeleton_horse": return ModTriggers.CLICK_SKELETON_HORSE;
			case "slime": return ModTriggers.CLICK_SLIME;
			case "spider": return ModTriggers.CLICK_SPIDER;
			case "squid": return ModTriggers.CLICK_SQUID;
			case "stray": return ModTriggers.CLICK_STRAY;
			case "vex": return ModTriggers.CLICK_VEX;
			case "villager": return ModTriggers.CLICK_VILLAGER;
			case "vindication_illager": return ModTriggers.CLICK_VINDICATION_ILLAGER;
			case "witch": return ModTriggers.CLICK_WITCH;
			case "wither_skeleton": return ModTriggers.CLICK_WITHER_SKELETON;
			case "wolf": return ModTriggers.CLICK_WOLF;
			case "zombie": return ModTriggers.CLICK_ZOMBIE;
			case "zombie_horse": return ModTriggers.CLICK_ZOMBIE_HORSE;
			case "zombie_pigman": return ModTriggers.CLICK_ZOMBIE_PIGMAN;
			case "zombie_villager": return ModTriggers.CLICK_ZOMBIE_VILLAGER;
			default: return null;
		}
	}

	private static void triggerAdvancement(IAdvancementGranter target, EntityPlayerMP player) {
		CustomTrigger trigger = target.getModTrigger();
		if (trigger != null) {
			trigger.trigger(player);
		}
	}
}
