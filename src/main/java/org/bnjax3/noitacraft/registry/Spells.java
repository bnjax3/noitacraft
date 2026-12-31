package org.bnjax3.noitacraft.registry;


import org.bnjax3.noitacraft.spell.main_classes.*;
import org.bnjax3.noitacraft.spell.spells.modifiers.*;
import org.bnjax3.noitacraft.spell.spells.other.*;
import org.bnjax3.noitacraft.spell.spells.projectiles.*;
import org.bnjax3.noitacraft.spell.spells.paths.*;

public class Spells {
    /*
    noita player hp = 100
    mc player hp = 20

    im taking this for damage calculations
    (dmg noita / 5 = dmg mc)

     */
    public static final ProjectileSpell SPARK_BOLT = (ProjectileSpell) new SparkBolt("spark_bolt",5, Entities.SPARK_BOLT_PROJECTILE, new ProjectileProperties()
        .setDamage(0.6f)
        .setCritChance(5)
        .setSpeed(1.5f)
        .setGravity(0.025f)
        .setLifetime(20).setKnockback(1)
    ).setDistPlayerFactor(0.15f).setCastDelay(0.05f).setSpread(-1);

    public static final ProjectileSpell SPARK_BOLT_TRIGGER = (ProjectileSpell) new ProjectileSpell("spark_bolt_trigger", SPARK_BOLT).setTrigger(1).setManaDrain(10);
    public static final ProjectileSpell SPARK_BOLT_TIMER = (ProjectileSpell) new ProjectileSpell("spark_bolt_timer", SPARK_BOLT).setTimer(1, 10).setManaDrain(10); // ahora si

    // porque sino /summon a cualquier proyectil crashea a la re bosta
    public static final ProjectileSpell DEFAULT_SPELL = new SparkBolt("default_spell",5, Entities.SPARK_BOLT_PROJECTILE, new ProjectileProperties().setDamage(0.6f));

    public static final ProjectileSpell BOUNCING_BURST = (ProjectileSpell) new BouncyBall("bouncing_burst",5, Entities.BOUNCING_BURST_PROJECTILE,
            new ProjectileProperties().setDamage((float)3/5).setGravity(0.025f).setSpeed(1.15f)
                    .setBounces(10)).setSpread(-1).setCastDelay(-0.03f).setLifetime(40).setRecoil(0.05f);

    public static final ProjectileSpell CHAINSAW = (ProjectileSpell) new Chainsaw("chainsaw",1, Entities.CHAINSAW_PROJECTILE,
            new ProjectileProperties().setLifetime(0).setSpeed(0).setDamage(12.75f/5)
    ).setRechargeTime(-0.17f).setSpread(6);

    public static final ProjectileSpell DISC = (ProjectileSpell) new Disc("disc",20, Entities.DISC_PROJECTILE,
            new ProjectileProperties().setDamage(4).setFriendlyFire(true).setBounces(2)
                    .setSpeed(0.9f).setGravity(0.025f).setLifetime(20)).setCastDelay(0.17f).setSpread(2).setRecoil(0.2f);

    public static final ProjectileSpell SAWBLADE = (ProjectileSpell) new Sawblade("sawblade",40, Entities.SAWBLADE_PROJECTILE,
            new ProjectileProperties().setGravity(0.007f).setLifetime(100).setSpeed(1f).setFriendlyFire(true).setBounces(2)
                    .setDamage(6.5f)).setCastDelay(0.33f).setSpread(4).setRecoil(0.2f);

    public static final ProjectileSpell BUBBLE = (ProjectileSpell) new Bubble("bubble",5, Entities.BUBBLE_PROJECTILE,
            new ProjectileProperties().setSpeed(0.5f).setGravity(0).setBounces(20).setLifetime(200/6).setDamage(1)
    ).setSpread(23).setCastDelay(-0.08f);

    public static final ProjectileSpell BUBBLE_TRIGGER = (ProjectileSpell) new ProjectileSpell("bubble_trigger", BUBBLE
    ).setTrigger(1).setManaDrain(16);

    public static final ProjectileSpell SPITTER_BOLT = (ProjectileSpell) new Spitter("spitter_bolt",5, Entities.SPITTER_PROJECTILE,
        new ProjectileProperties().setLifetime(9).setSpeed(1.2f).setBounces(10).setGravity(0.01f).setDamage(1.5f)
    ).setCastDelay(-0.02f).setSpread(6);

    public static final ProjectileSpell SPITTER_BOLT_TIMER = (ProjectileSpell) new ProjectileSpell("spitter_bolt_timer", SPITTER_BOLT
    ).setTimer(1, 14).setManaDrain(16);

    public static final HollowEgg HOLLOW_EGG = (HollowEgg) new HollowEgg("holllow_egg", Entities.EGG_PROJECTILE,
        new ProjectileProperties()
    ).setTrigger(1).setManaDrain(30).setCastDelay(-0.2f);

    public static final MulticastSpell DOUBLE_CAST = new MulticastSpell("double_cast",0,2);
    public static final MulticastSpell TRIPLE_CAST = new MulticastSpell("triple_cast",2,3);
    public static final MulticastSpell QUAD_CAST = new MulticastSpell("quad_cast",5,4);

    public static final MulticastSpell DOUBLE_SCATTER = new MulticastSpell("double_scatter",0,2,10);
    public static final MulticastSpell TRIPLE_SCATTER = new MulticastSpell("triple_scatter",1, 3, 20);
    public static final MulticastSpell QUAD_SCATTER = new MulticastSpell("quad_scatter",2,4,40);

    public static final Spell ADD_MANA = new Spell("add_mana",new SpellProperties().setManaDrain(-30).setCastDelay(0.17f)).ofType(Type.MODIFIER);

    public static final Light LIGHT = (Light) new Light("light",10,1).ofType(Type.MODIFIER);
    public static final Light MORE_LIGHT = (Light) new Light("more_light",15,2).ofType(Type.MODIFIER);

    public static final Spell BOUNCES_PLUS = new Spell("bounces_plus", new SpellProperties().setBounces(10)).ofType(Type.MODIFIER);
    public static final Spell RECHARGE_MINUS = new Spell("recharge_minus",new SpellProperties().setRechargeTime(-0.33f).setCastDelay(-0.17f).setManaDrain(12)).ofType(Type.MODIFIER);
    public static final Spell SPEED_PLUS = new Spell("speed_plus", new SpellProperties().setSpeedMult(2.5f).setManaDrain(3)).ofType(Type.MODIFIER);
    public static final Spell HEAVY_SPREAD = new Spell("heavy_spread", new SpellProperties().setManaDrain(2).setCastDelay(-0.12f).setRechargeTime(-0.25f).setSpread(720)).ofType(Type.MODIFIER);
    public static final Spell LIFETIME_PLUS = new Spell("lifetime_plus", new SpellProperties().setManaDrain(40).setLifetime(40).setCastDelay(0.22f)).ofType(Type.MODIFIER);

    public static final SpiralArc SPIRAL = (SpiralArc) new SpiralArc("spiral_arc", new SpellProperties().setCastDelay(-0.10f).setLifetime(16).setDamageBonus(2.5f)).ofType(Type.MODIFIER);

    public static final DmgMod DMG_PLUS = new DmgMod("damage_plus", new SpellProperties()
        .setManaDrain(5).setDamageBonus(2)
        .setRecoil(10).setCastDelay(0.083f));

    public static final DmgMod HEAVY_SHOT = new DmgMod("heavy_shot", new SpellProperties()
            .setManaDrain(7).setSpeedMult(0.3f)
            .setDamageBonus(6).setRecoil(50)
            .setCastDelay(0.17f).setKnockbackBonus(2));

    public static final DmgMod BLOODLUST = new DmgMod("bloodlust", new SpellProperties()
            .setRecoil(30).setDamageBonus(32.5f / 5)
            .setSpread(6).setCastDelay(0.13f)
            .setManaDrain(2).setFriendlyFire(true));

    public static final Spell SPREAD_MINUS = new Spell("reduce_spread", new SpellProperties()
        .setManaDrain(1).setSpread(-60)).ofType(Type.MODIFIER);

    public static final LongDistCast LONG_DISTANCE_CAST = (LongDistCast) new LongDistCast("long_distance_cast", Entities.LONG_DIST_CAST, new ProjectileProperties()
        .setDamage(0).setLifetime(1).setSpeed(4)
    ).setDistPlayerFactor(0).setExpiration(1).setCastDelay(-0.083f).ofType(Type.UTILITY);

    public static final RechargeWandSpell RECHARGE_WAND = (RechargeWandSpell) new RechargeWandSpell("recharge_wand", new SpellProperties().setManaDrain(20).setRechargeTime(-0.42f)).ofType(Type.UTILITY);

    public static final Alpha ALPHA = new Alpha("alpha", new SpellProperties().setManaDrain(40).setCastDelay(0.25f));
    public static final Gamma GAMMA = new Gamma("gamma", new SpellProperties().setManaDrain(40).setCastDelay(0.25f));
    public static final Tau TAU = new Tau("tau", new SpellProperties().setManaDrain(90).setCastDelay(0.583f));
    public static final Mu MU = new Mu("mu", new SpellProperties().setManaDrain(120).setCastDelay(0.833f));
    public static final Phi PHI = new Phi("phi", new SpellProperties().setManaDrain(120).setCastDelay(0.833f));
    public static final Sigma SIGMA = new Sigma("sigma", new SpellProperties().setManaDrain(120).setCastDelay(0.5f));
    public static final Zeta ZETA = new Zeta("zeta", new SpellProperties().setManaDrain(10));
}
