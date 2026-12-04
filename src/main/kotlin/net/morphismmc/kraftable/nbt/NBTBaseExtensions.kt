package net.morphismmc.kraftable.nbt

import net.minecraft.nbt.NBTBase

val NBTBase.type: Int
    get() = id.toInt()

val NBTBase.typeName: String
    get() = NBTBase.getTypeName(type)
