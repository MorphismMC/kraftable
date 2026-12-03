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

fun <E> objOpenHashSetOf(vararg elements: E): ObjectSet<E>
    = ObjectOpenHashSet<E>().apply { elements.forEach { add(it) } }

fun <E> objOpenHashSetOf(elements: Collection<E>): ObjectSet<E>
    = ObjectOpenHashSet(elements)

// endregion

// region boolean

fun booleanOpenHashSetOf(vararg elements: Boolean): BooleanSet
    = BooleanOpenHashSet().apply { elements.forEach { add(it) } }

fun booleanOpenHashSetOf(elements: Collection<Boolean>): BooleanSet
    = BooleanOpenHashSet(elements)

// endregion

// region byte

fun byteOpenHashSetOf(vararg elements: Byte): ByteSet
    = ByteOpenHashSet().apply { elements.forEach { add(it) } }

fun byteOpenHashSetOf(elements: Collection<Byte>): ByteSet
    = ByteOpenHashSet(elements)

// endregion

// region char

fun charOpenHashSetOf(vararg elements: Char): CharSet
    = CharOpenHashSet().apply { elements.forEach { add(it) } }

fun charOpenHashSetOf(elements: Collection<Char>): CharSet
    = CharOpenHashSet(elements)

// endregion

// region double

fun doubleOpenHashSetOf(vararg elements: Double): DoubleSet
    = DoubleOpenHashSet().apply { elements.forEach { add(it) } }

fun doubleOpenHashSetOf(elements: Collection<Double>): DoubleSet
    = DoubleOpenHashSet(elements)

// endregion

// region float

fun floatOpenHashSetOf(vararg elements: Float): FloatSet
    = FloatOpenHashSet().apply { elements.forEach { add(it) } }

fun floatOpenHashSetOf(elements: Collection<Float>): FloatSet
    = FloatOpenHashSet(elements)

// endregion

// region int

fun intOpenHashSetOf(vararg elements: Int): IntSet
    = IntOpenHashSet().apply { elements.forEach { add(it) } }

fun intOpenHashSetOf(elements: Collection<Int>): IntSet
    = IntOpenHashSet(elements)

// endregion

// region long

fun longOpenHashSetOf(vararg elements: Long): LongSet
    = LongOpenHashSet().apply { elements.forEach { add(it) } }

fun longOpenHashSetOf(elements: Collection<Long>): LongSet
    = LongOpenHashSet(elements)

// endregion

// region short

fun shortOpenHashSetOf(vararg elements: Short): ShortSet
    = ShortOpenHashSet().apply { elements.forEach { add(it) } }

fun shortOpenHashSetOf(elements: Collection<Short>): ShortSet
    = ShortOpenHashSet(elements)

// endregion

// region reference

fun <E> referenceOpenHashSetOf(vararg elements: E): ReferenceSet<E>
    = ReferenceOpenHashSet<E>().apply { elements.forEach { add(it) } }

fun <E> referenceOpenHashSetOf(elements: Collection<E>): ReferenceSet<E>
    = ReferenceOpenHashSet(elements)

// endregion