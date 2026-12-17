package net.tropicraft.core.common.worldgen;

import net.minecraft.world.WorldType;

public class TCWorldType extends WorldType {

    // Since there's no extra logic here the game goes back to the DEFAULT worldtype when selecting the Tropical Realm

    public TCWorldType()
    {
        super("TROPICS");
    }

    @Override
    public boolean isCustomizable()
    {
        return false;
    }

    // somehow trigger this
    // TropicraftWorldUtils.teleportPlayer(player);
}