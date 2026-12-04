package net.morphismmc.kraftable.text

import net.minecraft.util.text.TextFormatting

operator fun TextFormatting.plus(s: String) = "$this$s"

operator fun TextFormatting.plus(o: TextFormatting) = "$this$o"