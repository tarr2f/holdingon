package dev.tarr2f.holdingon;

import org.vmstudio.visor.api.VisorAPI;
import org.vmstudio.visor.api.common.HandType;
import org.vmstudio.visor.api.common.player.VRPlayer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HandBlockCollide {
    public void getBlockTouch() {
        LocalPlayer playerMC = Minecraft.getInstance().player;
        if (playerMC == null) {return; }

        VRPlayer playerVR = VisorAPI.getVRPlayer(playerMC);
        if (playerVR == null) {return; }

        // logic lightly inspired by: package org.vmstudio.visor.core.client.tasks.types.TaskSwing.java   line 158-...
        for (HandType hand : HandType.values()) {
            Vec3 handPos = playerVR.getPoseData().getHand(hand).getPositionVec3();
            AABB handHitbox = (new AABB(handPos, handPos)).inflate(0.4);
            Block(handHitbox, playerMC);
        }
    }

    public void Block(AABB handBox, LocalPlayer playerMC) {
        Level playerLevel = playerMC.level();
        BlockState collidiingblock = playerLevel.getBlockState(BlockPos.containing(handBox.minX, handBox.minY, handBox.minZ));

        VoxelShape collidingBlockShape = collidiingblock.getCollisionShape(playerLevel, BlockPos.containing(handBox.minX, handBox.minY, handBox.minZ));

        if (!collidingBlockShape.isEmpty()) {

        }
    }
}




