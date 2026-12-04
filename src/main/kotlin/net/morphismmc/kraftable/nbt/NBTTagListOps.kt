package net.morphismmc.kraftable.nbt

import net.minecraft.nbt.NBTBase
import net.minecraft.nbt.NBTTagEnd
import net.minecraft.nbt.NBTTagList
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

val NBTTagList.size: Int
    get() = tagCount()

val NBTTagList.indices: IntRange
    get() = 0 until size

val NBTTagList.lastIndex: Int
    get() = size - 1

fun NBTTagList.isNotEmpty(): Boolean = !isEmpty

@OptIn(ExperimentalContracts::class)
fun NBTTagList?.isNullOrEmpty(): Boolean {
    contract {
        returns(false) implies (this@isNullOrEmpty != null)
    }
    return this == null || isEmpty
}

fun NBTTagList?.orEmpty(): NBTTagList = this ?: NBTTagList()

fun NBTTagList.getOrNull(index: Int): NBTBase? = get(index).takeUnless { it is NBTTagEnd }

inline fun NBTTagList.forEach(action: (NBTBase) -> Unit) {
    for (i in 0 until tagCount()) {
        action(get(i))
    }
}

inline fun NBTTagList.forEachIndexed(action: (index: Int, tag: NBTBase) -> Unit) {
    for (i in 0 until tagCount()) {
        action(i, get(i))
    }
}

fun NBTTagList.add(tag: NBTBase): Boolean {
    val before = size
    appendTag(tag)
    return size != before
}

fun NBTTagList.add(index: Int, tag: NBTBase) {
    if (index !in 0..size) {
        throw IndexOutOfBoundsException("Index: $index, Size: $size")
    }
    val before = size
    appendTag(tag)
    if (size == before) {
        return
    }
    for (i in lastIndex downTo index + 1) {
        set(i, get(i - 1))
    }
    set(index, tag)
}

fun NBTTagList.addAll(tags: Iterable<NBTBase>): Boolean {
    val before = size
    tags.forEach { appendTag(it) }
    return size != before
}

fun NBTTagList.remove(tag: NBTBase): Boolean {
    val index = indexOf(tag)
    if (index < 0) {
        return false
    }
    removeTag(index)
    return true
}

fun NBTTagList.removeAt(index: Int): NBTBase = removeTag(index)

fun NBTTagList.removeAll(tags: Iterable<NBTBase>): Boolean {
    var modified = false
    tags.forEach { tag ->
        while (remove(tag)) {
            modified = true
        }
    }
    return modified
}

fun NBTTagList.removeFirst(): NBTBase {
    if (isEmpty) {
        throw NoSuchElementException("List is empty.")
    }
    return removeTag(0)
}

fun NBTTagList.removeLast(): NBTBase {
    if (isEmpty) {
        throw NoSuchElementException("List is empty.")
    }
    return removeTag(lastIndex)
}

fun NBTTagList.clear() {
    for (i in lastIndex downTo 0) {
        removeTag(i)
    }
}

operator fun NBTTagList.plusAssign(tag: NBTBase) {
    appendTag(tag)
}

operator fun NBTTagList.minusAssign(tag: NBTBase) {
    remove(tag)
}

operator fun NBTTagList.plus(tag: NBTBase): NBTTagList = toNBTTagList().apply { appendTag(tag) }

operator fun NBTTagList.plus(tags: Iterable<NBTBase>): NBTTagList = toNBTTagList().apply {
    tags.forEach { appendTag(it) }
}

operator fun NBTTagList.minus(tag: NBTBase): NBTTagList = toNBTTagList().apply { remove(tag) }

fun Iterable<NBTBase>.toNBTTagList(): NBTTagList = NBTTagList().also { list ->
    forEach { list.appendTag(it) }
}

inline fun <T : NBTBase> NBTTagList(size: Int, delegate: (Int) -> T): NBTTagList {
    val list = NBTTagList()
    for (i in 0 until size)
        list.appendTag(delegate(i))
    return list
}