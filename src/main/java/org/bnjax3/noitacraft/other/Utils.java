package org.bnjax3.noitacraft.other;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.item.SpellItem;

public abstract class Utils {
    // shit name i know
    public static final int UNIVERSAL_SLOT_PIXEL_SEPARATION = 18; // USPS for shrot
    private static final char CFFTIMC = ' '; // CharForFillingThatIMayChange for long

    public static MutableComponent addCharUntilLength(MutableComponent textComponent, String data, int length){
        for (int i = 0; i < length - textComponent.getString().length() - data.length(); i++){
            textComponent.append(String.valueOf(CFFTIMC));
        }
        textComponent.append(data);
        return textComponent;
    }
    public static MutableComponent FormatTooltipData(String resourceLocation, String data){
        MutableComponent text = Component.translatable(resourceLocation);
        return addCharUntilLength(text, data,20);
    }

    public static MutableComponent FormatTooltipData(String resourceLocation, int data, String extra)
    { return FormatTooltipData(resourceLocation, data + extra);}
    public static MutableComponent FormatTooltipData(String resourceLocation, float data, String extra)
    { return FormatTooltipData(resourceLocation, Utils.Textify(data) + extra );}
    public static MutableComponent FormatTooltipData(String resourceLocation, boolean data, String extra)
    { return FormatTooltipData(resourceLocation, Utils.Textify(data) + extra);}
    public static MutableComponent FormatTooltipData(String resourceLocation, int data)
    { return FormatTooltipData(resourceLocation, data, "");}
    public static MutableComponent FormatTooltipData(String resourceLocation, float data)
    { return FormatTooltipData(resourceLocation, data, "");}
    public static MutableComponent FormatTooltipData(String resourceLocation, boolean data)
    { return FormatTooltipData(resourceLocation, data, "");}


    public static MutableComponent FormatSpellDescription(SpellItem item){
        String resourceLocation = "tooltip." + item.getDescriptionId().substring(5);
        return Component.translatable(resourceLocation);
    }

    public static String Textify(boolean v){
        return v ? Component.translatable("generic.noitacraft.true").getString() : Component.translatable("generic.noitacraft.false").getString();
    }

    public static String Textify(float v){
        return (v % 1 != 0) ? String.valueOf(v) : String.valueOf((int) v);
    }

    public static CompoundTag toWandNBT(SpellItem[] spellItems) {
        CompoundTag nbt = new CompoundTag();
        ListTag list = new ListTag();

        for (SpellItem spellItem : spellItems) {
            if (spellItem != null) {
                list.add(StringTag.valueOf(spellItem.spell.name));
            } else {
                list.add(StringTag.valueOf("null"));
            }
        }

        nbt.put("SpellItems", list);
        return nbt;
    }
    // y aca tmb
    public static SpellItem[] fromWandNBT(CompoundTag nbt) {
        ListTag spellsNBT = nbt.getList("SpellItems", Tag.TAG_STRING);
        SpellItem[] spellItems = new SpellItem[spellsNBT.size()];
        for (int i = 0; i < spellsNBT.size(); i++) {
            String name = spellsNBT.getString(i);
            var item = BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, name));
            if (item instanceof SpellItem spellItem) {
                spellItems[i] = spellItem;
            } else {
                spellItems[i] = null;
            }
        }
        return spellItems;
    }

    public static int secsToTicks(double secs){
        // if the decimal part of the seconds is less or equal to 0.01 seconds, ignore it
        // if the decimal part is higher, round up
        // 1 tick --- 1/20 sec or 0.05f sec
        int whole = (int) Math.floor(secs * 20);
        if ((secs * 20) - whole <= 0.01f) {
            return whole;
        } else {
            return whole + 1;
        }
    }
}
