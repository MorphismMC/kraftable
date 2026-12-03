@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.booleans.BooleanIterator
import it.unimi.dsi.fastutil.bytes.ByteIterator
import it.unimi.dsi.fastutil.chars.CharIterator
import it.unimi.dsi.fastutil.doubles.DoubleIterator
import it.unimi.dsi.fastutil.floats.FloatIterator
import it.unimi.dsi.fastutil.ints.IntIterator
import it.unimi.dsi.fastutil.longs.LongIterator
import it.unimi.dsi.fastutil.objects.ObjectIterator
import it.unimi.dsi.fastutil.shorts.ShortIterator

fun <E> emptyObjIterator(): ObjectIterator<E> = EmptyObjectIterator as ObjectIterator<E>

fun emptyBooleanIterator(): BooleanIterator = EmptyBooleanIterator

fun emptyByteIterator(): ByteIterator = EmptyByteIterator

fun emptyCharIterator(): CharIterator = EmptyCharIterator

fun emptyDoubleIterator(): DoubleIterator = EmptyDoubleIterator

fun emptyFloatIterator(): FloatIterator = EmptyFloatIterator

fun emptyIntIterator(): IntIterator = EmptyIntIterator

fun emptyLongIterator(): LongIterator = EmptyLongIterator

fun emptyShortIterator(): ShortIterator = EmptyShortIterator

fun <E> emptyReferenceIterator(): ObjectIterator<E> = EmptyReferenceIterator as ObjectIterator<E>