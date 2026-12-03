@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.booleans.BooleanSet
import it.unimi.dsi.fastutil.bytes.ByteSet
import it.unimi.dsi.fastutil.chars.CharSet
import it.unimi.dsi.fastutil.doubles.DoubleSet
import it.unimi.dsi.fastutil.floats.FloatSet
import it.unimi.dsi.fastutil.ints.IntSet
import it.unimi.dsi.fastutil.longs.LongSet
import it.unimi.dsi.fastutil.objects.ObjectSet
import it.unimi.dsi.fastutil.objects.ReferenceSet
import it.unimi.dsi.fastutil.shorts.ShortSet

fun <E> emptyObjSet(): ObjectSet<E> = EmptyObjectSet as ObjectSet<E>

fun emptyBooleanSet(): BooleanSet = EmptyBooleanSet

fun emptyByteSet(): ByteSet = EmptyByteSet

fun emptyCharSet(): CharSet = EmptyCharSet

fun emptyDoubleSet(): DoubleSet = EmptyDoubleSet

fun emptyFloatSet(): FloatSet = EmptyFloatSet

fun emptyIntSet(): IntSet = EmptyIntSet

fun emptyLongSet(): LongSet = EmptyLongSet

fun emptyShortSet(): ShortSet = EmptyShortSet

fun <E> emptyReferenceSet(): ReferenceSet<E> = EmptyReferenceSet as ReferenceSet<E>