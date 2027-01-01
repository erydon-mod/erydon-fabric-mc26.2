package com.oliver.erydon.client.pom;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

/** An immutable RGBA lookup recreated by the texture manager for either rendering backend. */
final class LookupTexture extends ReloadableTexture {
    private static final TextureMetadataSection NEAREST = new TextureMetadataSection(
            false, true, MipmapStrategy.AUTO, TextureMetadataSection.DEFAULT_ALPHA_CUTOFF_BIAS);

    private final byte[] pixels;
    private final int width;
    private final int height;

    private LookupTexture(Identifier id, byte[] rgba, int width, int height) {
        super(id);
        if (width <= 0 || height <= 0 || rgba.length != (long) width * height * 4) {
            throw new IllegalArgumentException("Unexpected lookup byte count " + rgba.length);
        }
        this.pixels = rgba;
        this.width = width;
        this.height = height;
    }

    static void install(Identifier id, byte[] rgba, int width, int height) {
        Minecraft.getInstance().getTextureManager().registerAndLoad(id, new LookupTexture(id, rgba, width, height));
    }

    @Override
    public TextureContents loadContents(ResourceManager manager) {
        NativeImage image = new NativeImage(width, height, false);
        image.getPixelBytes().put(pixels);
        return new TextureContents(image, NEAREST);
    }
}
