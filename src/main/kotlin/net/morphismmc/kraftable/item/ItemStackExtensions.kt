package net.morphismmc.kraftable.item

import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTTagCompound

fun ItemStack.copy(count: Int = 1): ItemStack = copy().also { it.count = count }

fun ItemStack.copy(count: Int = 1, meta: Int = 0): ItemStack = copy().also {
    it.count = count
    it.itemDamage = meta
}

fun ItemStack.copy(count: Int = 1, meta: Int = 0, tag: NBTTagCompound?): ItemStack = copy().also {
    it.count = count
    it.itemDamage = meta
    it.tagCompound = tag
}