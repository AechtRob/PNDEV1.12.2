package net.lepidodendron.entity.render;

public final class BookRenderContext {
    private BookRenderContext() {}

    public static boolean isEntity() {
        return hasCaller("vazkii.patchouli.client.book.page.PageEntity",
                "net.lepidodendron.util.patchouli.GenderedEntityPage");
    }

    public static boolean isMultiblock() {
        return hasCaller("vazkii.patchouli.client.book.page.PageMultiblock",
                "net.lepidodendron.util.patchouli.PlantVariantPage");
    }

    // Rendering hooks can add frames between the page and the renderer.
    private static boolean hasCaller(String page, String customPage) {
        for (StackTraceElement frame : new Throwable().getStackTrace()) {
            String name = frame.getClassName();
            if (page.equals(name) || customPage.equals(name)) return true;
        }
        return false;
    }
}
