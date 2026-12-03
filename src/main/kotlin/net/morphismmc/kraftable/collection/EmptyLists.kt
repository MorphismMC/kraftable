@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.booleans.BooleanList
import it.unimi.dsi.fastutil.bytes.ByteList
import it.unimi.dsi.fastutil.chars.CharList
import it.unimi.dsi.fastutil.doubles.DoubleList
import it.unimi.dsi.fastutil.floats.FloatList
import it.unimi.dsi.fastutil.ints.IntList
import it.unimi.dsi.fastutil.longs.LongList
import it.unimi.dsi.fastutil.objects.ObjectList
import it.unimi.dsi.fastutil.objects.ReferenceList
import it.unimi.dsi.fastutil.shorts.ShortList

fun <E> emptyObjList(): ObjectList<E> = EmptyObjectList as ObjectList<E>

fun emptyBooleanList(): BooleanList = EmptyBooleanList

fun emptyByteList(): ByteList = EmptyByteList

fun emptyCharList(): CharList = EmptyCharList

fun emptyDoubleList(): DoubleList = EmptyDoubleList

fun emptyFloatList(): FloatList = EmptyFloatList

fun emptyIntList(): IntList = EmptyIntList

fun emptyLongList(): LongList = EmptyLongList

fun emptyShortList(): ShortList = EmptyShortList

fun <E> emptyReferenceList(): ReferenceList<E> = EmptyReferenceList as ReferenceList<E>