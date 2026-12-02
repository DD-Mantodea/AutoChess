package com.mantodea.autochess.chess;

import net.minecraft.resources.ResourceLocation;

public class ChessModelDefinition {
    public final ResourceLocation geometry;

    public final ResourceLocation texture;

    public final ResourceLocation animation;

    public final float scale;

    public final float offsetX;

    public final float offsetY;

    public final float offsetZ;

    public ChessModelDefinition(ResourceLocation geometry, ResourceLocation texture, ResourceLocation animation, float scale, float offsetX, float offsetY, float offsetZ) {
        this.geometry = geometry;

        this.texture = texture;
        
        this.animation = animation;

        this.scale = scale;

        this.offsetX = offsetX;

        this.offsetY = offsetY;

        this.offsetZ = offsetZ;
    }
}
