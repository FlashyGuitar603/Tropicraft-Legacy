package net.tropicraft.core.common.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.tropicraft.Info;
import net.tropicraft.core.registry.ItemRegistry;

import javax.annotation.Nonnull;
import java.util.List;

public class ItemDart extends ItemTropicraft/*Colored*/ {
/*
    // But man, do I not understand how NBT works
    private static final String[] tooltipText;
    public TextFormatting textFormatting;
    public static int color;
    public String name;

    public static final ItemDart[] dartNames = new ItemDart[128];

    public ItemDart(int id, int color, String name, TextFormatting textFormatting) {
        super("dart");
        setHasSubtypes(true);
    }

    public void getSubItems(final Item item, CreativeTabs tab, final List par3List) {
        if (!isInCreativeTab(tab)) return;
        for (int i = 0; i < ItemDart.dartNames.length; ++i) {
            par3List.add(new ItemStack(ItemRegistry.dart, 1, i));
        }
    }

    @Override
    public boolean getShareTag() {
        return true;
    }

    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack itemstack, final EntityPlayer ent, final List list, final boolean wat) {
        list.clear();
        list.add(
                ItemDart.tooltipText[itemstack.getItemDamage()]
                        + (new TextComponentTranslation(net.minecraft.util.text.translation.I18n.translateToLocal("dart.tropicraft:prefix.name")))
                        + " "
                        + (new TextComponentTranslation(net.minecraft.util.text.translation.I18n.translateToLocal("dart.tropicraft:" + ItemDart.dartNames[itemstack.getItemDamage()] + ".name"))));
    }

    public static ItemDart getDart(ItemStack stack) {
        if (stack.getItem() != ItemRegistry.dart || !stack.hasTagCompound()) {
            return null;
        }
        NBTTagCompound nbt = stack.getTagCompound();
        return ItemDart.dartNames[nbt.getByte("DartID")];
    }

    @Override
    public int getColor(ItemStack itemstack, int tintIndex) {
        ItemDart dart = getDart(itemstack);
        return (tintIndex == 0 || dart == null ? 16777215 : ItemDart.color);
    }

    @Override
    public @Nonnull String getItemStackDisplayName(@Nonnull ItemStack stack) {
        ItemDart dart = getDart(stack);
        if (dart != null) {
            return dart.textFormatting.toString() + TextFormatting.BOLD + super.getItemStackDisplayName(stack);
        }
        return super.getItemStackDisplayName(stack);
    }

    static {
        //dartNames = new String[] { "paralyze", "poison", "moveSlowdown", "harm", "confusion", "hunger", "weakness" };
        //colors = new int[] { 16758271, 2461347, 13621209, 14672442, 5322747, 14754852, 7129087 };
        tooltipText = new String[]{"§d", "§3", "§7", "§6", "§1", "§4", "§9"};
    }

    @Override
    public String getUnlocalizedName(ItemStack itemstack) {
        @Nonnull
        String name = getUnlocalizedName();
        ItemDart dart = getDart(itemstack);
        if (dart != null) {
            name = Info.MODID + ".dart." + dart.dartNames;
        }

        return name;
    }*/
}