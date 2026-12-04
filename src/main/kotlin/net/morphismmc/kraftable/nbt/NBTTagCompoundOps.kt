package net.morphismmc.kraftable.nbt

import net.minecraft.nbt.NBTBase
import net.minecraft.nbt.NBTTagByteArray
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.nbt.NBTTagIntArray
import net.minecraft.nbt.NBTTagList
import net.minecraft.nbt.NBTTagString

operator fun NBTTagCompound.get(key: String): NBTBase? = getTag(key)

operator fun NBTTagCompound.set(key: String, tag: NBTBase) = setTag(key, tag)

operator fun NBTTagCompound.contains(key: String): Boolean = hasKey(key)

fun NBTTagCompound.isNotEmpty(): Boolean = !isEmpty

fun NBTTagCompound.getStringOrNull(key: String): String? = (getTag(key) as? NBTTagString)?.string

fun NBTTagCompound.getCompoundOrNull(key: String): NBTTagCompound? = getTag(key) as? NBTTagCompound

fun NBTTagCompound.getListOrNull(key: String): NBTTagList? = getTag(key) as? NBTTagList

fun NBTTagCompound.getByteArrayOrNull(key: String): ByteArray? = (getTag(key) as? NBTTagByteArray)?.byteArray

fun NBTTagCompound.getIntArrayOrNull(key: String): IntArray? = (getTag(key) as? NBTTagIntArray)?.intArray

fun NBTTagCompound.remove(key: String): NBTBase? {
    val tag = getTag(key)
    removeTag(key)
    return tag
}

fun NBTTagCompound.clear() {
    for (key in keySet.toList()) {
        removeTag(key)
    }
}

fun NBTTagCompound.putAll(map: Map<String, NBTBase>) {
    map.forEach { (key, tag) -> setTag(key, tag) }
}

inline fun NBTTagCompound.getOrPut(key: String, defaultValue: () -> NBTBase): NBTBase {
    getTag(key)?.let { return it }
    val tag = defaultValue()
    setTag(key, tag)
    return tag
}

operator fun NBTTagCompound.plusAssign(other: NBTTagCompound) {
    merge(other)
}

inline fun NBTTagCompound.forEach(action: (key: String, tag: NBTBase) -> Unit) {
    for (key in keySet) {
        action(key, getTag(key))
    }
}

fun NBTTagCompound.toMap(): Map<String, NBTBase> = keySet.associateWith { getTag(it) }

fun Map<String, NBTBase>.toNBTTagCompound(): NBTTagCompound = NBTTagCompound().also { compound ->
    forEach { (key, tag) -> compound.setTag(key, tag) }
}

inline fun NBTTagCompound(size: Int, delegate: (Int) -> Pair<String, NBTBase>): NBTTagCompound {
    val list = NBTTagCompound()
    for (i in 0 until size) {
        val (key, value) = delegate(i)
        list.setTag(key, value)
    }
    return list
}