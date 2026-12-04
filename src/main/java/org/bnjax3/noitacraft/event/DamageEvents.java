package org.bnjax3.noitacraft.event;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.damageSources.NoHurtTime;

@EventBusSubscriber(modid = Noitacraft.MOD_ID)
public class DamageEvents {
    @SubscribeEvent
    public static void onLivingAttack(Post event) {
        LivingEntity entity = event.getEntity();
        DamageSource damageSource = event.getSource();

        if (entity.level().isClientSide()) {
            return;
        }

        if (damageSource instanceof NoHurtTime && entity.invulnerableTime > 10) {
            entity.invulnerableTime = 10;
        }
    }
}