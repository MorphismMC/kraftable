@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import net.minecraft.util.NonNullList

// TODO: Int identity map support?

fun <E> emptyNonNullList(): NonNullList<E> = EmptyNonNullList as NonNullList<E>

internal object EmptyNonNullList : NonNullList<Nothing>() {
    override val size: Int
        get() = 0

    override fun get(i: Int): Nothing = throw UnsupportedOperationException()

    override fun set(i: Int, v: Nothing): Nothing = throw UnsupportedOperationException()

    override fun add(i: Int, v: Nothing) = throw UnsupportedOperationException()

    override fun remove(o: Nothing?): Boolean = false

    override fun clear() = throw UnsupportedOperationException()

    override fun equals(o: Any?): Boolean = o is NonNullList<*> && o.isEmpty()

    override fun hashCode(): Int = 0

    override fun toString(): String = "[]"
}

fun <E> nonNullListOf(vararg elements: E): NonNullList<E> = NonNullList.create<E>().also {
    elements.forEach { element -> it.add(element) }
}