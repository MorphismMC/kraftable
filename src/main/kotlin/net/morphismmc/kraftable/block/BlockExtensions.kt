package net.morphismmc.kraftable.block

import net.minecraft.block.Block
import net.minecraft.item.ItemStack

val Block.stack
    get() = getStack()

fun Block.getStack(count: Int = 1, meta: Int = 0) = ItemStack(this, count, meta)

