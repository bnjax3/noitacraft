package org.bnjax3.noitacraft.spell.spells.other;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.bnjax3.noitacraft.item.SpellItem;
import org.bnjax3.noitacraft.item.WandItem;
import org.bnjax3.noitacraft.other.Mather;
import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.other.Utils;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

public class Zeta extends Spell {
    public Zeta(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data, RefInt draws, RefInt recursion) {
        if (data.livingEntity instanceof Player){
            ArrayList<Spell> avaliable = new ArrayList<>();
            for (ItemStack stack : (data.livingEntity).getAllSlots()){
                CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
                if (stack.getItem() instanceof WandItem && tag.contains("SpellItems")){
                    SpellItem[] spellItems = Utils.fromWandNBT(tag.getCompound("SpellItems"));
                    for (SpellItem spellItem : spellItems) {
                        if (spellItem.spell != Spell.EMPTY) {
                            avaliable.add(spellItem.spell);
                        }
                    }
                }
            }
            shots.add(new Shot(avaliable.get(Mather.RANDOM.nextInt(avaliable.size()))));
        }
    }
}