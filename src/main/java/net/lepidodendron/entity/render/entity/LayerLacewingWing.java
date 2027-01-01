package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraLacewing;
import net.lepidodendron.entity.EntityPrehistoricFloraLacewing.Type;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.util.ResourceLocation;

import java.util.EnumMap;
import java.util.Locale;

public final class LayerLacewingWing implements LayerRenderer<EntityPrehistoricFloraLacewing> {
    private static final EnumMap<Type, ResourceLocation> WINGS = new EnumMap<>(Type.class);
    private final RenderLacewing renderer;

    static {
        for (Type type : Type.values()) {
            String prefix = type == Type.KRIKA || type == Type.NUDDSIA || type == Type.KARENINA
                    ? "" : "lacewing_";
            WINGS.put(type, new ResourceLocation(LepidodendronMod.MODID,
                    "textures/entities/" + prefix + type.name().toLowerCase(Locale.ROOT) + "_wing.png"));
        }
    }

    public LayerLacewingWing(RenderLacewing renderer) {
        this.renderer = renderer;
    }

    public static ResourceLocation texture(Type type) {
        return WINGS.get(type);
    }

    @Override
    public void doRenderLayer(EntityPrehistoricFloraLacewing mob, float swing, float amount,
                              float partial, float age, float yaw, float pitch, float scale) {
        if (mob.isInvisible()) return;
        renderer.bindTexture(texture(mob.getPNType()));
        GlStateManager.pushMatrix();
        try {
            // The texture supplies the opacity, including fully opaque wing markings.
            GlStateManager.color(1F, 1F, 1F, 1F);
            GlStateManager.enableNormalize();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            renderer.getModelFromArray(mob).render(mob, swing, amount, age, yaw, pitch, scale);
        } finally {
            GlStateManager.disableBlend();
            GlStateManager.disableNormalize();
            GlStateManager.popMatrix();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }
}