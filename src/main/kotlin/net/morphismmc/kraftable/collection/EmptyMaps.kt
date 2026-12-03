@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.bytes.*
import it.unimi.dsi.fastutil.chars.*
import it.unimi.dsi.fastutil.doubles.*
import it.unimi.dsi.fastutil.floats.*
import it.unimi.dsi.fastutil.ints.*
import it.unimi.dsi.fastutil.longs.*
import it.unimi.dsi.fastutil.objects.*
import it.unimi.dsi.fastutil.shorts.*

// region object

fun <K, V> emptyOpenHashMap(): Object2ObjectMap<K, V> = EmptyObject2ObjectMap as Object2ObjectMap<K, V>

fun <K> emptyObj2BooleanOpenHashMap(): Object2BooleanMap<K> = EmptyObject2BooleanMap as Object2BooleanMap<K>

fun <K> emptyObj2ByteOpenHashMap(): Object2ByteMap<K> = EmptyObject2ByteMap as Object2ByteMap<K>

fun <K> emptyObj2CharOpenHashMap(): Object2CharMap<K> = EmptyObject2CharMap as Object2CharMap<K>

fun <K> emptyObj2DoubleOpenHashMap(): Object2DoubleMap<K> = EmptyObject2DoubleMap as Object2DoubleMap<K>

fun <K> emptyObj2FloatOpenHashMap(): Object2FloatMap<K> = EmptyObject2FloatMap as Object2FloatMap<K>

fun <K> emptyObj2IntOpenHashMap(): Object2IntMap<K> = EmptyObject2IntMap as Object2IntMap<K>

fun <K> emptyObj2LongOpenHashMap(): Object2LongMap<K> = EmptyObject2LongMap as Object2LongMap<K>

fun <K> emptyObj2ShortOpenHashMap(): Object2ShortMap<K> = EmptyObject2ShortMap as Object2ShortMap<K>

fun <K, V> emptyObj2ReferenceOpenHashMap(): Object2ReferenceMap<K, V> = EmptyObject2ReferenceMap as Object2ReferenceMap<K, V>

// endregion

// region byte

fun <V> emptyByte2ObjOpenHashMap(): Byte2ObjectMap<V> = EmptyByte2ObjectMap as Byte2ObjectMap<V>

fun emptyByte2BooleanOpenHashMap(): Byte2BooleanMap = EmptyByte2BooleanMap

fun emptyByte2ByteOpenHashMap(): Byte2ByteMap = EmptyByte2ByteMap

fun emptyByte2CharOpenHashMap(): Byte2CharMap = EmptyByte2CharMap

fun emptyByte2DoubleOpenHashMap(): Byte2DoubleMap = EmptyByte2DoubleMap

fun emptyByte2FloatOpenHashMap(): Byte2FloatMap = EmptyByte2FloatMap

fun emptyByte2IntOpenHashMap(): Byte2IntMap = EmptyByte2IntMap

fun emptyByte2LongOpenHashMap(): Byte2LongMap = EmptyByte2LongMap

fun emptyByte2ShortOpenHashMap(): Byte2ShortMap = EmptyByte2ShortMap

fun <V> emptyByte2ReferenceOpenHashMap(): Byte2ReferenceMap<V> = EmptyByte2ReferenceMap as Byte2ReferenceMap<V>

// endregion

// region char

fun <V> emptyChar2ObjOpenHashMap(): Char2ObjectMap<V> = EmptyChar2ObjectMap as Char2ObjectMap<V>

fun emptyChar2BooleanOpenHashMap(): Char2BooleanMap = EmptyChar2BooleanMap

fun emptyChar2ByteOpenHashMap(): Char2ByteMap = EmptyChar2ByteMap

fun emptyChar2CharOpenHashMap(): Char2CharMap = EmptyChar2CharMap

fun emptyChar2DoubleOpenHashMap(): Char2DoubleMap = EmptyChar2DoubleMap

fun emptyChar2FloatOpenHashMap(): Char2FloatMap = EmptyChar2FloatMap

fun emptyChar2IntOpenHashMap(): Char2IntMap = EmptyChar2IntMap

fun emptyChar2LongOpenHashMap(): Char2LongMap = EmptyChar2LongMap

fun emptyChar2ShortOpenHashMap(): Char2ShortMap = EmptyChar2ShortMap

fun <V> emptyChar2ReferenceOpenHashMap(): Char2ReferenceMap<V> = EmptyChar2ReferenceMap as Char2ReferenceMap<V>

// endregion

// region double

fun <V> emptyDouble2ObjOpenHashMap(): Double2ObjectMap<V> = EmptyDouble2ObjectMap as Double2ObjectMap<V>

fun emptyDouble2BooleanOpenHashMap(): Double2BooleanMap = EmptyDouble2BooleanMap

fun emptyDouble2ByteOpenHashMap(): Double2ByteMap = EmptyDouble2ByteMap

fun emptyDouble2CharOpenHashMap(): Double2CharMap = EmptyDouble2CharMap

fun emptyDouble2DoubleOpenHashMap(): Double2DoubleMap = EmptyDouble2DoubleMap

fun emptyDouble2FloatOpenHashMap(): Double2FloatMap = EmptyDouble2FloatMap

fun emptyDouble2IntOpenHashMap(): Double2IntMap = EmptyDouble2IntMap

fun emptyDouble2LongOpenHashMap(): Double2LongMap = EmptyDouble2LongMap

fun emptyDouble2ShortOpenHashMap(): Double2ShortMap = EmptyDouble2ShortMap

fun <V> emptyDouble2ReferenceOpenHashMap(): Double2ReferenceMap<V> = EmptyDouble2ReferenceMap as Double2ReferenceMap<V>

// endregion

// region float

fun <V> emptyFloat2ObjOpenHashMap(): Float2ObjectMap<V> = EmptyFloat2ObjectMap as Float2ObjectMap<V>

fun emptyFloat2BooleanOpenHashMap(): Float2BooleanMap = EmptyFloat2BooleanMap

fun emptyFloat2ByteOpenHashMap(): Float2ByteMap = EmptyFloat2ByteMap

fun emptyFloat2CharOpenHashMap(): Float2CharMap = EmptyFloat2CharMap

fun emptyFloat2DoubleOpenHashMap(): Float2DoubleMap = EmptyFloat2DoubleMap

fun emptyFloat2FloatOpenHashMap(): Float2FloatMap = EmptyFloat2FloatMap

fun emptyFloat2IntOpenHashMap(): Float2IntMap = EmptyFloat2IntMap

fun emptyFloat2LongOpenHashMap(): Float2LongMap = EmptyFloat2LongMap

fun emptyFloat2ShortOpenHashMap(): Float2ShortMap = EmptyFloat2ShortMap

fun <V> emptyFloat2ReferenceOpenHashMap(): Float2ReferenceMap<V> = EmptyFloat2ReferenceMap as Float2ReferenceMap<V>

// endregion

// region int

fun <V> emptyInt2ObjOpenHashMap(): Int2ObjectMap<V> = EmptyInt2ObjectMap as Int2ObjectMap<V>

fun emptyInt2BooleanOpenHashMap(): Int2BooleanMap = EmptyInt2BooleanMap

fun emptyInt2ByteOpenHashMap(): Int2ByteMap = EmptyInt2ByteMap

fun emptyInt2CharOpenHashMap(): Int2CharMap = EmptyInt2CharMap

fun emptyInt2DoubleOpenHashMap(): Int2DoubleMap = EmptyInt2DoubleMap

fun emptyInt2FloatOpenHashMap(): Int2FloatMap = EmptyInt2FloatMap

fun emptyInt2IntOpenHashMap(): Int2IntMap = EmptyInt2IntMap

fun emptyInt2LongOpenHashMap(): Int2LongMap = EmptyInt2LongMap

fun emptyInt2ShortOpenHashMap(): Int2ShortMap = EmptyInt2ShortMap

fun <V> emptyInt2ReferenceOpenHashMap(): Int2ReferenceMap<V> = EmptyInt2ReferenceMap as Int2ReferenceMap<V>

// endregion

// region long

fun <V> emptyLong2ObjOpenHashMap(): Long2ObjectMap<V> = EmptyLong2ObjectMap as Long2ObjectMap<V>

fun emptyLong2BooleanOpenHashMap(): Long2BooleanMap = EmptyLong2BooleanMap

fun emptyLong2ByteOpenHashMap(): Long2ByteMap = EmptyLong2ByteMap

fun emptyLong2CharOpenHashMap(): Long2CharMap = EmptyLong2CharMap

fun emptyLong2DoubleOpenHashMap(): Long2DoubleMap = EmptyLong2DoubleMap

fun emptyLong2FloatOpenHashMap(): Long2FloatMap = EmptyLong2FloatMap

fun emptyLong2IntOpenHashMap(): Long2IntMap = EmptyLong2IntMap

fun emptyLong2LongOpenHashMap(): Long2LongMap = EmptyLong2LongMap

fun emptyLong2ShortOpenHashMap(): Long2ShortMap = EmptyLong2ShortMap

fun <V> emptyLong2ReferenceOpenHashMap(): Long2ReferenceMap<V> = EmptyLong2ReferenceMap as Long2ReferenceMap<V>

// endregion

// region short

fun <V> emptyShort2ObjOpenHashMap(): Short2ObjectMap<V> = EmptyShort2ObjectMap as Short2ObjectMap<V>

fun emptyShort2BooleanOpenHashMap(): Short2BooleanMap = EmptyShort2BooleanMap

fun emptyShort2ByteOpenHashMap(): Short2ByteMap = EmptyShort2ByteMap

fun emptyShort2CharOpenHashMap(): Short2CharMap = EmptyShort2CharMap

fun emptyShort2DoubleOpenHashMap(): Short2DoubleMap = EmptyShort2DoubleMap

fun emptyShort2FloatOpenHashMap(): Short2FloatMap = EmptyShort2FloatMap

fun emptyShort2IntOpenHashMap(): Short2IntMap = EmptyShort2IntMap

fun emptyShort2LongOpenHashMap(): Short2LongMap = EmptyShort2LongMap

fun emptyShort2ShortOpenHashMap(): Short2ShortMap = EmptyShort2ShortMap

fun <V> emptyShort2ReferenceOpenHashMap(): Short2ReferenceMap<V> = EmptyShort2ReferenceMap as Short2ReferenceMap<V>

// endregion

// region reference

fun <K, V> emptyReference2ObjOpenHashMap(): Reference2ObjectMap<K, V> = EmptyReference2ObjectMap as Reference2ObjectMap<K, V>

fun <K> emptyReference2BooleanOpenHashMap(): Reference2BooleanMap<K> = EmptyReference2BooleanMap as Reference2BooleanMap<K>

fun <K> emptyReference2ByteOpenHashMap(): Reference2ByteMap<K> = EmptyReference2ByteMap as Reference2ByteMap<K>

fun <K> emptyReference2CharOpenHashMap(): Reference2CharMap<K> = EmptyReference2CharMap as Reference2CharMap<K>

fun <K> emptyReference2DoubleOpenHashMap(): Reference2DoubleMap<K> = EmptyReference2DoubleMap as Reference2DoubleMap<K>

fun <K> emptyReference2FloatOpenHashMap(): Reference2FloatMap<K> = EmptyReference2FloatMap as Reference2FloatMap<K>

fun <K> emptyReference2IntOpenHashMap(): Reference2IntMap<K> = EmptyReference2IntMap as Reference2IntMap<K>

fun <K> emptyReference2LongOpenHashMap(): Reference2LongMap<K> = EmptyReference2LongMap as Reference2LongMap<K>

fun <K> emptyReference2ShortOpenHashMap(): Reference2ShortMap<K> = EmptyReference2ShortMap as Reference2ShortMap<K>

fun <K, V> emptyReference2ReferenceOpenHashMap(): Reference2ReferenceMap<K, V> = EmptyReference2ReferenceMap as Reference2ReferenceMap<K, V>

// endregion