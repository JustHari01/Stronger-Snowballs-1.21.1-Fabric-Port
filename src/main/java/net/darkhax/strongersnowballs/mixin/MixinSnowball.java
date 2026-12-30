// Adapted from Darkhax by JustHari01 for Fabric 1.21.1, 2026-12-30. LGPL-2.1-only.
package net.darkhax.strongersnowballs.mixin;

import net.darkhax.strongersnowballs.StrongerSnowballsCommon;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SnowballEntity.class)
public class MixinSnowball {
    @Inject(method = "onEntityHit", at = @At("RETURN"), require = 1)
    private void strongerSnowballs$hit(EntityHitResult hit, CallbackInfo ci) {
        SnowballEntity self = (SnowballEntity)(Object)this;
        if (self.getWorld().isClient || !(hit.getEntity() instanceof LivingEntity target)) return;
        var mod = StrongerSnowballsCommon.instance;
        var cfg = mod.config;
        if (cfg.snowballDamage > 0 && (cfg.damageAllMobs || target.getType().isIn(mod.HURT_BY_SNOW))) {
            target.damage(self.getDamageSources().thrown(self, self.getOwner()), cfg.snowballDamage);
        }
        var slow = cfg.slownessEffect;
        if (slow.enabled && slow.durationTicks > 0 && !target.getType().isIn(mod.IMMUNE)
                && StrongerSnowballsCommon.tryPercentage(slow.chance)) {
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, slow.durationTicks, slow.amplifier));
        }
    }
}
