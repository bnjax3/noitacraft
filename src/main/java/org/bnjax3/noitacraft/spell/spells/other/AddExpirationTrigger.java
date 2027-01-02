package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.spell.main_classes.*;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

import static org.bnjax3.noitacraft.item.WandItem.makeGroup;

public class AddExpirationTrigger extends Spell {
    public AddExpirationTrigger(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data) {
        for (int i = parser.index; i < data.spells.length; i++){
            Spell target = parser.nextSpell(data.spells);
            ArrayList<Integer> toDiscard = new ArrayList<>();
            switch (target.type){
                case PROJECTILE, MATERIAL, STATIC, UTILITY: {
                    if (target instanceof ProjectileSpell){
                        Shot shot = new Shot(((ProjectileSpell) target).copyOf((ProjectileSpell) target).setExpiration(1));
                        shot.setPayload(makeGroup(parser, data.copyOf().setDraws(1)));
                        toDiscard.add(parser.index);
                        shots.add(shot);
                        parser.discard.addAll(toDiscard);
                    }
                    break;
                }
                case MODIFIER: {
                    toDiscard.add(parser.index);
                }
            }
        }
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }
}