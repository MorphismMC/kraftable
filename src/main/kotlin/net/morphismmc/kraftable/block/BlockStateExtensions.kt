package net.morphismmc.kraftable.block

import net.minecraft.block.state.IBlockState
import net.minecraft.item.ItemStack

fun IBlockState.toItem(amount: Int = 1): ItemStack
    = ItemStack(block, amount, block.getMetaFromState(this))