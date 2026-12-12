package net.morphismmc.kraftable.item

import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTTagCompound

val Item.stack: ItemStack
    get() = getStack()

fun Item.getStack(count: Int = 1, meta: Int = 0): ItemStack = ItemStack(this, count, meta)

fun Item.getStack(count: Int = 1, meta: Int = 0, tag: NBTTagCompound?): ItemStack
    = ItemStack(this, count, meta).apply { tagCompound = tag }