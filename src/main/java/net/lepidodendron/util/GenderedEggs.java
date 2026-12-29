package net.lepidodendron.util;

import net.minecraft.nbt.NBTTagCompound;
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

    // Hatchers read the creature suffix before PNType. Never leave the parent's sex in either.
    public static void writeEgg(NBTTagCompound tag, Class<?> parent, String creature, String variant) {
        if (SEX_VARIANTS.get(parent)) {
            int separator = creature.indexOf('@');
            creature = (separator < 0 ? creature : creature.substring(0, separator)) + "@gendered";
            variant = "gendered";
        }
        tag.setString("creature", creature);
        if (variant != null) {
            tag.setString("PNType", variant);
        }
    }

    public static boolean forCreature(String creatureId) {
        if (creatureId.isEmpty()) {
            return false;
        }
        EntityEntry entry = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(creatureId));
        return entry != null && SEX_VARIANTS.get(entry.getEntityClass());
    }
}
