package dev.lyphium.suppressor.data;

import net.kyori.adventure.key.Key;

public record BlockPosition(Key world, int x, int y, int z) {
}
