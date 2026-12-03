package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.booleans.*
import it.unimi.dsi.fastutil.bytes.*
import it.unimi.dsi.fastutil.chars.*
import it.unimi.dsi.fastutil.doubles.*
import it.unimi.dsi.fastutil.floats.*
import it.unimi.dsi.fastutil.ints.*
import it.unimi.dsi.fastutil.longs.*
import it.unimi.dsi.fastutil.objects.*
import it.unimi.dsi.fastutil.shorts.*

// region object

fun <E> objArrayListOf(vararg elements: E): ObjectList<E>
    = ObjectArrayList<E>().apply { elements.forEach { add(it) } }

fun <E> objArrayListOf(elements: Collection<E>): ObjectList<E>
    = ObjectArrayList(elements)

// endregion

// region boolean

fun booleanArrayListOf(vararg elements: Boolean): BooleanList
    = BooleanArrayList().apply { elements.forEach { add(it) } }

fun booleanArrayListOf(elements: Collection<Boolean>): BooleanList
    = BooleanArrayList(elements)

// endregion

// region byte

fun byteArrayListOf(vararg elements: Byte): ByteList
    = ByteArrayList().apply { elements.forEach { add(it) } }

fun byteArrayListOf(elements: Collection<Byte>): ByteList
    = ByteArrayList(elements)

// endregion

// region char

fun charArrayListOf(vararg elements: Char): CharList
    = CharArrayList().apply { elements.forEach { add(it) } }

fun charArrayListOf(elements: Collection<Char>): CharList
    = CharArrayList(elements)

// endregion

// region double

fun doubleArrayListOf(vararg elements: Double): DoubleList
    = DoubleArrayList().apply { elements.forEach { add(it) } }

fun doubleArrayListOf(elements: Collection<Double>): DoubleList
    = DoubleArrayList(elements)

// endregion

// region float

fun floatArrayListOf(vararg elements: Float): FloatList
    = FloatArrayList().apply { elements.forEach { add(it) } }

fun floatArrayListOf(elements: Collection<Float>): FloatList
    = FloatArrayList(elements)

// endregion

// region int

fun intArrayListOf(vararg elements: Int): IntList
    = IntArrayList().apply { elements.forEach { add(it) } }

fun intArrayListOf(elements: Collection<Int>): IntList
    = IntArrayList(elements)

// endregion

// region long

fun longArrayListOf(vararg elements: Long): LongList
    = LongArrayList().apply { elements.forEach { add(it) } }

fun longArrayListOf(elements: Collection<Long>): LongList
    = LongArrayList(elements)

// endregion

// region short

fun shortArrayListOf(vararg elements: Short): ShortList
    = ShortArrayList().apply { elements.forEach { add(it) } }

fun shortArrayListOf(elements: Collection<Short>): ShortList
    = ShortArrayList(elements)

// endregion

// region reference

fun <E> referenceArrayListOf(vararg elements: E): ReferenceList<E>
    = ReferenceArrayList<E>().apply { elements.forEach { add(it) } }

fun <E> referenceArrayListOf(elements: Collection<E>): ReferenceList<E>
    = ReferenceArrayList(elements)

// endregion