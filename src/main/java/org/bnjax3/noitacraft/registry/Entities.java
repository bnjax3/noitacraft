package org.bnjax3.noitacraft.registry;


import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.entity.projectiles.*;

public class Entities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, Noitacraft.MOD_ID);

// PROJECTILES
public static final DeferredHolder<EntityType<?>, EntityType<SparkBoltProjectile>> SPARK_BOLT_PROJECTILE =
    ENTITY_TYPES.register("spark_bolt", () -> EntityType.Builder.<SparkBoltProjectile>of(SparkBoltProjectile::new, MobCategory.MISC)
        .sized(0.5f, 0.5f).build("spark_bolt"));

    public static final DeferredHolder<EntityType<?>, EntityType<BouncyBallProjectile>> BOUNCING_BURST_PROJECTILE =
        ENTITY_TYPES.register("bouncing_burst", () -> EntityType.Builder.<BouncyBallProjectile>of(BouncyBallProjectile::new, MobCategory.MISC)
            .sized(0.4f, 0.4f).build("bouncing_burst"));

    public static final DeferredHolder<EntityType<?>, EntityType<BubbleProjectile>> BUBBLE_PROJECTILE =
        ENTITY_TYPES.register("bubble", () -> EntityType.Builder.<BubbleProjectile>of(BubbleProjectile::new, MobCategory.MISC)
            .sized(0.4f, 0.4f).build("bubble"));

    public static final DeferredHolder<EntityType<?>, EntityType<ChainsawProjectile>> CHAINSAW_PROJECTILE =
        ENTITY_TYPES.register("chainsaw", () -> EntityType.Builder.<ChainsawProjectile>of(ChainsawProjectile::new, MobCategory.MISC)
            .sized(0.5f, 0.5f).build("chainsaw"));

    public static final DeferredHolder<EntityType<?>, EntityType<DiscProjectile>> DISC_PROJECTILE =
        ENTITY_TYPES.register("disc", () -> EntityType.Builder.<DiscProjectile>of(DiscProjectile::new, MobCategory.MISC)
            .sized(0.3f, 0.6f).build("disc"));

    public static final DeferredHolder<EntityType<?>, EntityType<SawbladeProjectile>> SAWBLADE_PROJECTILE =
        ENTITY_TYPES.register("sawblade", () -> EntityType.Builder.<SawbladeProjectile>of(SawbladeProjectile::new, MobCategory.MISC)
            .sized(0.4f, 1.2f).build("sawblade"));

    public static final DeferredHolder<EntityType<?>, EntityType<SpitterProjectile>> SPITTER_PROJECTILE =
        ENTITY_TYPES.register("spitter", () -> EntityType.Builder.<SpitterProjectile>of(SpitterProjectile::new, MobCategory.MISC)
            .sized(0.4f, 0.4f).build("spitter"));

    public static final DeferredHolder<EntityType<?>, EntityType<EggProjectile>> EGG_PROJECTILE =
        ENTITY_TYPES.register("egg_projectile", () -> EntityType.Builder.<EggProjectile>of(EggProjectile::new, MobCategory.MISC)
            .sized(0.4f, 0.5f).build("egg_projectile"));

    public static final DeferredHolder<EntityType<?>, EntityType<LongDistanceCastProjectile>> LONG_DIST_CAST =
        ENTITY_TYPES.register("long_dist_cast", () -> EntityType.Builder.<LongDistanceCastProjectile>of(LongDistanceCastProjectile::new, MobCategory.MISC)
            .sized(0.4f, 0.5f).build("long_dist_cast"));



    public static void register(IEventBus eventBus){
        ENTITY_TYPES.register(eventBus);
    }

}
