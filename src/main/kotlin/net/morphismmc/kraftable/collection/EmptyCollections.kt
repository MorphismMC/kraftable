@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.booleans.BooleanCollection
import it.unimi.dsi.fastutil.bytes.ByteCollection
import it.unimi.dsi.fastutil.chars.CharCollection
import it.unimi.dsi.fastutil.doubles.DoubleCollection
import it.unimi.dsi.fastutil.floats.FloatCollection
import it.unimi.dsi.fastutil.ints.IntCollection
import it.unimi.dsi.fastutil.longs.LongCollection
import it.unimi.dsi.fastutil.objects.ObjectCollection
import it.unimi.dsi.fastutil.objects.ReferenceCollection
import it.unimi.dsi.fastutil.shorts.ShortCollection

fun <E> emptyObjCollection(): ObjectCollection<E> = EmptyObjectCollection as ObjectCollection<E>

fun emptyBooleanCollection(): BooleanCollection = EmptyBooleanCollection

fun emptyByteCollection(): ByteCollection = EmptyByteCollection

fun emptyCharCollection(): CharCollection = EmptyCharCollection

fun emptyDoubleCollection(): DoubleCollection = EmptyDoubleCollection

fun emptyFloatCollection(): FloatCollection = EmptyFloatCollection

fun emptyIntCollection(): IntCollection = EmptyIntCollection

fun emptyLongCollection(): LongCollection = EmptyLongCollection

fun emptyShortCollection(): ShortCollection = EmptyShortCollection

fun <E> emptyReferenceCollection(): ReferenceCollection<E> = EmptyReferenceCollection as ReferenceCollection<E>