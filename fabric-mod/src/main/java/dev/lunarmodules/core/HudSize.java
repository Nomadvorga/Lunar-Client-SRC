package dev.lunarmodules.core;

/** Constructor order of the original HudSize factory, not width-first. */
public record HudSize(int minHeight, int height, int maxHeight,
                      int minWidth, int width, int maxWidth) {}
