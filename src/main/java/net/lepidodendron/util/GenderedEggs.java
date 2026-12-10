package net.lepidodendron.util;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class GenderedEggs {
    private static final ClassValue<Boolean> SEX_VARIANTS = new ClassValue<Boolean>() {
        @Override
        protected Boolean computeValue(Class<?> entityClass) {
            Class<?> variantType;
            try {
                variantType = entityClass.getMethod("getPNType").getReturnType();
            } catch (NoSuchMethodException ignored) {
                return false;
            }

            Object[] variants = variantType.getEnumConstants();
            if (variants == null || variants.length != 2) {
                return false;
            }

            // Only combine variants when sex is the entity's entire PNType.
            String first = ((Enum<?>) variants[0]).name();
            String second = ((Enum<?>) variants[1]).name();
            return ("MALE".equals(first) && "FEMALE".equals(second))
                    || ("FEMALE".equals(first) && "MALE".equals(second));
        }
    };

    private GenderedEggs() {}

    public static boolean forCreature(String creatureId) {
        if (creatureId.isEmpty()) {
            return false;
        }
        EntityEntry entry = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(creatureId));
        return entry != null && SEX_VARIANTS.get(entry.getEntityClass());
    }
}
