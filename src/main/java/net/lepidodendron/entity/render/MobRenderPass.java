package net.lepidodendron.entity.render;

import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.*;
import net.lepidodendron.entity.render.entity.*;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

/** Only the world renderer uses Forge's late pass. Keep ordinary previews and unrelated layers intact. */
@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(modid = LepidodendronMod.MODID, value = Side.CLIENT)
public enum MobRenderPass {
    NORMAL, BODY_ONLY, LAYERS_ONLY, WHOLE;

    // No entity references, queues or per-frame sorting. Unknown classes use the vanilla pass.
    private static final Map<Class<?>, MobRenderPass> MODES = new IdentityHashMap<>();
    private static final Set<Class<?>> LAYERS = Collections.newSetFromMap(new IdentityHashMap<>());
    private static boolean sawLatePass;
    private static boolean enabled;
    private static Boolean cameraSubmerged;

    static {
        register(WHOLE,
                EntityPrehistoricFloraAnthracomedusa.class,
                EntityPrehistoricFloraArchaeocydippida.class,
                EntityPrehistoricFloraAttenborites.class,
                EntityPrehistoricFloraBatofasciculus.class,
                EntityPrehistoricFloraBertratis.class,
                EntityPrehistoricFloraBurgessomedusa.class,
                EntityPrehistoricFloraCordubia.class,
                EntityPrehistoricFloraCtenorhabdotus.class,
                EntityPrehistoricFloraCyclomedusa.class,
                EntityPrehistoricFloraDaihuoides.class,
                EntityPrehistoricFloraEdiacaria.class,
                EntityPrehistoricFloraEoandromeda.class,
                EntityPrehistoricFloraEoporpita.class,
                EntityPrehistoricFloraEulithota.class,
                EntityPrehistoricFloraGemmactena.class,
                EntityPrehistoricFloraIchnusa.class,
                EntityPrehistoricFloraJellyfish1.class,
                EntityPrehistoricFloraJellyfish2.class,
                EntityPrehistoricFloraJellyfish3.class,
                EntityPrehistoricFloraJellyfish4.class,
                EntityPrehistoricFloraJellyfish5.class,
                EntityPrehistoricFloraJellyfish6.class,
                EntityPrehistoricFloraJellyfish7.class,
                EntityPrehistoricFloraJellyfish_Palaeo1.class,
                EntityPrehistoricFloraJellyfish_Palaeo2.class,
                EntityPrehistoricFloraJellyfish_Palaeo3.class,
                EntityPrehistoricFloraJellyfish_Palaeo4.class,
                EntityPrehistoricFloraJellyfish_Precambrian.class,
                EntityPrehistoricFloraMedusina.class,
                EntityPrehistoricFloraNimbia.class,
                EntityPrehistoricFloraOctomedusa.class,
                EntityPrehistoricFloraPalaeoctenophora.class,
                EntityPrehistoricFloraPlectodiscus.class,
                EntityPrehistoricFloraProthysanostoma.class,
                EntityPrehistoricFloraPseudodiscophyllum.class,
                EntityPrehistoricFloraRhizostomites.class,
                EntityPrehistoricFloraSemaeostomites.class,
                EntityPrehistoricFloraThaumactena.class);
        register(LAYERS_ONLY,
                EntityPrehistoricFloraArchaboilus.class,
                EntityPrehistoricFloraArgentinala.class,
                EntityPrehistoricFloraCanadia.class,
                EntityPrehistoricFloraCratosirex.class,
                EntityPrehistoricFloraCyanorus.class,
                EntityPrehistoricFloraDamselfly.class,
                EntityPrehistoricFloraDiscophyllum.class,
                EntityPrehistoricFloraDragonfly.class,
                EntityPrehistoricFloraEldonia.class,
                EntityPrehistoricFloraErasipteroides.class,
                EntityPrehistoricFloraFortiholcorpa.class,
                EntityPrehistoricFloraGerarusInsect.class,
                EntityPrehistoricFloraHaikouichthys.class,
                EntityPrehistoricFloraHangingfly.class,
                EntityPrehistoricFloraHeliobranchia.class,
                EntityPrehistoricFloraHydrocraspedota.class,
                EntityPrehistoricFloraHypophylloceras.class,
                EntityPrehistoricFloraItalophlebia.class,
                EntityPrehistoricFloraJuracimbrophlebia.class,
                EntityPrehistoricFloraKujiberotha.class,
                EntityPrehistoricFloraLocustopsis.class,
                EntityPrehistoricFloraMayfly.class,
                EntityPrehistoricFloraMeganeura.class,
                EntityPrehistoricFloraMeganeurites.class,
                EntityPrehistoricFloraMeganeuropsis.class,
                EntityPrehistoricFloraMegasecoptera.class,
                EntityPrehistoricFloraNamurotypus.class,
                EntityPrehistoricFloraPalaeodictyoptera.class,
                EntityPrehistoricFloraPapiliomaris.class,
                EntityPrehistoricFloraParopsonema.class,
                EntityPrehistoricFloraPlesioblattogryllus.class,
                EntityPrehistoricFloraPricyclopyge.class,
                EntityPrehistoricFloraProtozygoptera.class,
                EntityPrehistoricFloraPtychoceras.class,
                EntityPrehistoricFloraPycnophlebia.class,
                EntityPrehistoricFloraRafaeliana.class,
                EntityPrehistoricFloraRotaciurca.class,
                EntityPrehistoricFloraScorpionfly.class,
                EntityPrehistoricFloraTarracodiscus.class,
                EntityPrehistoricFloraTegopelte.class,
                EntityPrehistoricFloraTitanoptera.class,
                EntityPrehistoricFloraLacewing.class,
                EntityPrehistoricFloraOdaraia.class,
                EntityPrehistoricFloraStonefly.class);
        Collections.addAll(LAYERS,
                LayerArchaboilusWing.class,
                LayerArchaeocydippidaBody.class,
                LayerArchaeocydippidaEmissive.class,
                LayerArgentinalaWing.class,
                LayerAttenborites1.class,
                LayerAttenborites2.class,
                LayerCanadiaFrills.class,
                LayerCratosirexWing.class,
                LayerCtenorhabdotusEmissive.class,
                LayerCyanorusBody.class,
                LayerDaihuoidesBody.class,
                LayerDamselflyWing.class,
                LayerDiscophyllumCap.class,
                LayerDragonflyWing.class,
                LayerEldoniaCap.class,
                LayerErasipteroidesWing.class,
                LayerFortiholcorpaWing.class,
                LayerGerarusWing.class,
                LayerHaikouichthysFins.class,
                LayerHangingflyWing.class,
                LayerHeliobranchiaCap.class,
                LayerHydrocraspedotaCap.class,
                LayerHypophyllocerasEmissive.class,
                LayerItalophlebiaWing.class,
                LayerJuracimbrophlebiaWing.class,
                LayerKujiberothaWing.class,
                LayerLocustopsisWing.class,
                LayerMayflyWing.class,
                LayerMeganeuraWing.class,
                LayerMeganeuritesWing.class,
                LayerMeganeuropsisWing.class,
                LayerMegasecopteraWing.class,
                LayerNamurotypusWing.class,
                LayerLacewingWing.class,
                LayerOdaraiaShell.class,
                LayerPalaeoctenophoraBody.class,
                LayerPalaeoctenophoraEmissive.class,
                LayerPalaeodictyopteraWing.class,
                LayerPapiliomarisShell.class,
                LayerParopsonemaCap.class,
                LayerPlesioblattogryllusWing.class,
                LayerPricyclopygeEmissive.class,
                LayerProtozygopteraWing.class,
                LayerPtychoceras.class,
                LayerPycnophlebiaWing.class,
                LayerRafaelianaWing.class,
                LayerRotaciurcaTentacle.class,
                LayerScorpionflyWing.class,
                LayerStoneflyWing.class,
                LayerTarracodiscusCap.class,
                LayerTegopelteShell.class,
                LayerTitanopteraWing.class);
    }

    private static void register(MobRenderPass mode, Class<?>... types) {
        for (Class<?> type : types) MODES.put(type, mode);
    }

    @SubscribeEvent
    public static void beginFrame(TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.START) return;
        // Probe with a complete single-pass frame before relying on pass 1.
        int setting = LepidodendronConfig.translucentMobRendering;
        enabled = sawLatePass && (setting == 2 || (setting == 1 && !FMLClientHandler.instance().hasOptifine()));
        sawLatePass = false;
        cameraSubmerged = null;
    }

    private static boolean cameraInWater() {
        if (cameraSubmerged == null) {
            Minecraft client = Minecraft.getMinecraft();
            Entity camera = client.getRenderViewEntity();
            cameraSubmerged = camera != null && camera.world != null
                    && ActiveRenderInfo.getBlockStateAtEntityViewpoint(camera.world, camera,
                            client.getRenderPartialTicks()).getMaterial() == Material.WATER;
        }
        return cameraSubmerged;
    }

    private static MobRenderPass mode(Entity entity) {
        MobRenderPass mode = MODES.get(entity.getClass());
        if (mode == null || !entity.isAddedToWorld() || entity.isInvisible()) return NORMAL;
        // Forge draws water before pass 1. From outside, let the surface tint the entire mob.
        if (entity.isInWater() && !cameraInWater()) return NORMAL;
        return mode;
    }

    public static boolean shouldRender(Entity entity, int pass) {
        if (pass == 1) sawLatePass = true;
        if (!enabled) return pass == 0;
        MobRenderPass mode = mode(entity);
        return pass == 0 ? mode != WHOLE : pass == 1 && mode != NORMAL;
    }

    public static MobRenderPass current(Entity entity) {
        if (!enabled) return NORMAL;
        int pass = MinecraftForgeClient.getRenderPass();
        if (pass != 0 && pass != 1) return NORMAL;
        MobRenderPass mode = mode(entity);
        if (pass == 1) return mode;
        if (mode == LAYERS_ONLY) return BODY_ONLY;
        return NORMAL;
    }

    boolean secondary() {
        return this == LAYERS_ONLY;
    }

    void beginModel() {
        if (this == WHOLE) {
            GlStateManager.depthMask(false);
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        }
    }

    void endModel() {
        if (this == WHOLE) restore();
    }

    boolean drawsLayer(LayerRenderer<?> layer) {
        if (this == NORMAL || this == WHOLE) return true;
        return secondary() == LAYERS.contains(layer.getClass());
    }

    <T extends EntityLivingBase> void drawLayer(LayerRenderer<T> layer, T entity, float swing,
            float amount, float partial, float age, float yaw, float pitch, float scale) {
        boolean translucent = (secondary() || this == WHOLE) && LAYERS.contains(layer.getClass());
        if (translucent) GlStateManager.depthMask(false);
        try {
            layer.doRenderLayer(entity, swing, amount, partial, age, yaw, pitch, scale);
        } finally {
            if (translucent) restore();
        }
    }

    private static void restore() {
        GlStateManager.depthMask(true);
        GlStateManager.disableBlend();
        GlStateManager.color(1F, 1F, 1F, 1F);
    }
}
