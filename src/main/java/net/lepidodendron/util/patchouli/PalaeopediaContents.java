package net.lepidodendron.util.patchouli;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.lepidodendron.LepidodendronConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import vazkii.patchouli.client.book.BookContents;
import vazkii.patchouli.common.book.Book;
import vazkii.patchouli.common.book.BookRegistry;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Extend Patchouli's container scan with entry paths declared in the NonPN lists. */
public final class PalaeopediaContents extends BookContents {
    private static final ResourceLocation BOOK = new ResourceLocation("lepidodendron", "paleopedia");

    private PalaeopediaContents(Book book) {
        super(book);
    }

    // Patchouli registers books in pre-init and loads their contents at loadComplete.
    public static void install() {
        Book book = BookRegistry.INSTANCE.books.get(BOOK);
        if (book != null) book.contents = new PalaeopediaContents(book);
    }

    @Override
    protected void findFiles(String folder, List<ResourceLocation> files) {
        super.findFiles(folder, files);
        if ("entries".equals(folder)) {
            addPackEntries(Minecraft.getMinecraft().getResourceManager(), files);
        }
    }

    static boolean isLifePath(String path) {
        return path.matches("(plants|statics|fantasy|mobs)/[a-z0-9_./-]+")
                && !path.contains("..") && !path.contains("//") && !path.endsWith("/");
    }

    static void addPackEntries(IResourceManager resources, List<ResourceLocation> files) {
        Set<String> paths = new LinkedHashSet<>();
        for (String path : LepidodendronConfig.palaeopediaNonPNPlantChapter) paths.add(path.trim());
        for (String rule : LepidodendronConfig.palaeopediaNonPNLife) {
            int equals = rule.indexOf('=');
            if (equals > 0) paths.add(rule.substring(0, equals).trim());
        }
        Set<ResourceLocation> known = new HashSet<>(files);
        for (String path : paths) {
            if (!isLifePath(path)) continue;
            ResourceLocation id = new ResourceLocation(BOOK.getNamespace(), path);
            if (known.contains(id)) continue;
            // As with bundled entries, en_us defines existence. Patchouli loads the active locale.
            ResourceLocation file = new ResourceLocation(BOOK.getNamespace(),
                    "patchouli_books/" + BOOK.getPath() + "/en_us/entries/" + path + ".json");
            try (IResource resource = resources.getResource(file);
                 InputStreamReader reader = new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8)) {
                JsonObject entry = new JsonParser().parse(reader).getAsJsonObject();
                if (!entry.has("category") || !entry.has("name") || !entry.has("icon")
                        || !entry.has("pages") || !entry.get("pages").isJsonArray()) {
                    LogManager.getLogger().warn("Incomplete Palaeopedia resource pack entry {}", file);
                    continue;
                }
                files.add(id);
            } catch (FileNotFoundException absent) {
                // A configured pack may be disabled.
            } catch (IOException | RuntimeException error) {
                LogManager.getLogger().warn("Could not read Palaeopedia resource pack entry " + file, error);
            }
        }
    }
}
