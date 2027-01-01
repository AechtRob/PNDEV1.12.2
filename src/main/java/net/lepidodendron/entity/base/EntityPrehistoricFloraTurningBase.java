package net.lepidodendron.entity.base;

import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.lepidodendron.util.Functions;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.world.World;

public abstract class EntityPrehistoricFloraTurningBase extends EntityTameable implements IAnimatedEntity {
    @Override
    public boolean canEntityBeSeen(Entity target) {
        return Functions.canSeeTarget(this, target);
    }

    public void onJarBroken() {
        // Ground animals have no attachment to release.
    }

    protected void startJarFlight() {
        getNavigator().clearPath();
        onGround = false;
        collidedHorizontally = false;
        fallDistance = 0F;
        motionY = Math.max(motionY, 0.12D);
        velocityChanged = true;
    }


    protected EntityPrehistoricFloraTurningBase(World world) {
        super(world);
    }

    private boolean bodyTurnEnabled;
    boolean followingBodyTurn;

    public void enableBodyTurn() {
        bodyTurnEnabled = true;
    }

    public float getModelTurnRate() { return 0F; }

    public float getDefaultBodyTurnRate() { return 7F; }

    public float getBodyTurnEasing() { return 0.20F; }

    @Override
    public void onUpdate() {
        float previousBody = renderYawOffset;
        super.onUpdate();
        if (world.isRemote) {
            float rate = getModelTurnRate();
            if (bodyTurnEnabled && ModelTurn.updateMovingBody(this, previousBody, rate)) return;
            if (rate > 0F) {
                ModelTurn.updateBody(this, previousBody, rate);
            }
        }
    }

    @Override
    @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
    public boolean shouldRenderInPass(int pass) {
        return net.lepidodendron.entity.render.MobRenderPass.shouldRender(this, pass);
    }
}
