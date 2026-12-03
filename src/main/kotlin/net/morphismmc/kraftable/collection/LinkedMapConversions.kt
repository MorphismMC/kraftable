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

fun <K, V> openLinkedMapOf(vararg pairs: Pair<K, V>): Object2ObjectMap<K, V>
    = Object2ObjectLinkedOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2BooleanLinkedMapOf(vararg pairs: Pair<K, Boolean>): Object2BooleanMap<K>
    = Object2BooleanLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2ByteLinkedMapOf(vararg pairs: Pair<K, Byte>): Object2ByteMap<K>
    = Object2ByteLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2CharLinkedMapOf(vararg pairs: Pair<K, Char>): Object2CharMap<K>
    = Object2CharLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2DoubleLinkedMapOf(vararg pairs: Pair<K, Double>): Object2DoubleMap<K>
    = Object2DoubleLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2FloatLinkedMapOf(vararg pairs: Pair<K, Float>): Object2FloatMap<K>
    = Object2FloatLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2IntLinkedMapOf(vararg pairs: Pair<K, Int>): Object2IntMap<K>
    = Object2IntLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2LongLinkedMapOf(vararg pairs: Pair<K, Long>): Object2LongMap<K>
    = Object2LongLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openObj2ShortLinkedMapOf(vararg pairs: Pair<K, Short>): Object2ShortMap<K>
    = Object2ShortLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> openObj2ReferenceLinkedMapOf(vararg pairs: Pair<K, V>): Object2ReferenceMap<K, V>
    = Object2ReferenceLinkedOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region byte

fun <V> openByte2ObjLinkedMapOf(vararg pairs: Pair<Byte, V>): Byte2ObjectMap<V>
    = Byte2ObjectLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2BooleanLinkedMapOf(vararg pairs: Pair<Byte, Boolean>): Byte2BooleanMap
    = Byte2BooleanLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2ByteLinkedMapOf(vararg pairs: Pair<Byte, Byte>): Byte2ByteMap
    = Byte2ByteLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2CharLinkedMapOf(vararg pairs: Pair<Byte, Char>): Byte2CharMap
    = Byte2CharLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2DoubleLinkedMapOf(vararg pairs: Pair<Byte, Double>): Byte2DoubleMap
    = Byte2DoubleLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2FloatLinkedMapOf(vararg pairs: Pair<Byte, Float>): Byte2FloatMap
    = Byte2FloatLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2IntLinkedMapOf(vararg pairs: Pair<Byte, Int>): Byte2IntMap
    = Byte2IntLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2LongLinkedMapOf(vararg pairs: Pair<Byte, Long>): Byte2LongMap
    = Byte2LongLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openByte2ShortLinkedMapOf(vararg pairs: Pair<Byte, Short>): Byte2ShortMap
    = Byte2ShortLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> openByte2ReferenceLinkedMapOf(vararg pairs: Pair<Byte, V>): Byte2ReferenceMap<V>
    = Byte2ReferenceLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region char

fun <V> openChar2ObjLinkedMapOf(vararg pairs: Pair<Char, V>): Char2ObjectMap<V>
    = Char2ObjectLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2BooleanLinkedMapOf(vararg pairs: Pair<Char, Boolean>): Char2BooleanMap
    = Char2BooleanLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2ByteLinkedMapOf(vararg pairs: Pair<Char, Byte>): Char2ByteMap
    = Char2ByteLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2CharLinkedMapOf(vararg pairs: Pair<Char, Char>): Char2CharMap
    = Char2CharLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2DoubleLinkedMapOf(vararg pairs: Pair<Char, Double>): Char2DoubleMap
    = Char2DoubleLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2FloatLinkedMapOf(vararg pairs: Pair<Char, Float>): Char2FloatMap
    = Char2FloatLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2IntLinkedMapOf(vararg pairs: Pair<Char, Int>): Char2IntMap
    = Char2IntLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2LongLinkedMapOf(vararg pairs: Pair<Char, Long>): Char2LongMap
    = Char2LongLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openChar2ShortLinkedMapOf(vararg pairs: Pair<Char, Short>): Char2ShortMap
    = Char2ShortLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> openChar2ReferenceLinkedMapOf(vararg pairs: Pair<Char, V>): Char2ReferenceMap<V>
    = Char2ReferenceLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region double

fun <V> openDouble2ObjLinkedMapOf(vararg pairs: Pair<Double, V>): Double2ObjectMap<V>
    = Double2ObjectLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2BooleanLinkedMapOf(vararg pairs: Pair<Double, Boolean>): Double2BooleanMap
    = Double2BooleanLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2ByteLinkedMapOf(vararg pairs: Pair<Double, Byte>): Double2ByteMap
    = Double2ByteLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2CharLinkedMapOf(vararg pairs: Pair<Double, Char>): Double2CharMap
    = Double2CharLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2DoubleLinkedMapOf(vararg pairs: Pair<Double, Double>): Double2DoubleMap
    = Double2DoubleLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2FloatLinkedMapOf(vararg pairs: Pair<Double, Float>): Double2FloatMap
    = Double2FloatLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2IntLinkedMapOf(vararg pairs: Pair<Double, Int>): Double2IntMap
    = Double2IntLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2LongLinkedMapOf(vararg pairs: Pair<Double, Long>): Double2LongMap
    = Double2LongLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openDouble2ShortLinkedMapOf(vararg pairs: Pair<Double, Short>): Double2ShortMap
    = Double2ShortLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> openDouble2ReferenceLinkedMapOf(vararg pairs: Pair<Double, V>): Double2ReferenceMap<V>
    = Double2ReferenceLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region float

fun <V> openFloat2ObjLinkedMapOf(vararg pairs: Pair<Float, V>): Float2ObjectMap<V>
    = Float2ObjectLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2BooleanLinkedMapOf(vararg pairs: Pair<Float, Boolean>): Float2BooleanMap
    = Float2BooleanLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2ByteLinkedMapOf(vararg pairs: Pair<Float, Byte>): Float2ByteMap
    = Float2ByteLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2CharLinkedMapOf(vararg pairs: Pair<Float, Char>): Float2CharMap
    = Float2CharLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2DoubleLinkedMapOf(vararg pairs: Pair<Float, Double>): Float2DoubleMap
    = Float2DoubleLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2FloatLinkedMapOf(vararg pairs: Pair<Float, Float>): Float2FloatMap
    = Float2FloatLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2IntLinkedMapOf(vararg pairs: Pair<Float, Int>): Float2IntMap
    = Float2IntLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2LongLinkedMapOf(vararg pairs: Pair<Float, Long>): Float2LongMap
    = Float2LongLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openFloat2ShortLinkedMapOf(vararg pairs: Pair<Float, Short>): Float2ShortMap
    = Float2ShortLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> openFloat2ReferenceLinkedMapOf(vararg pairs: Pair<Float, V>): Float2ReferenceMap<V>
    = Float2ReferenceLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region int

fun <V> openInt2ObjLinkedMapOf(vararg pairs: Pair<Int, V>): Int2ObjectMap<V>
    = Int2ObjectLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2BooleanLinkedMapOf(vararg pairs: Pair<Int, Boolean>): Int2BooleanMap
    = Int2BooleanLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2ByteLinkedMapOf(vararg pairs: Pair<Int, Byte>): Int2ByteMap
    = Int2ByteLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2CharLinkedMapOf(vararg pairs: Pair<Int, Char>): Int2CharMap
    = Int2CharLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2DoubleLinkedMapOf(vararg pairs: Pair<Int, Double>): Int2DoubleMap
    = Int2DoubleLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2FloatLinkedMapOf(vararg pairs: Pair<Int, Float>): Int2FloatMap
    = Int2FloatLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2IntLinkedMapOf(vararg pairs: Pair<Int, Int>): Int2IntMap
    = Int2IntLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2LongLinkedMapOf(vararg pairs: Pair<Int, Long>): Int2LongMap
    = Int2LongLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openInt2ShortLinkedMapOf(vararg pairs: Pair<Int, Short>): Int2ShortMap
    = Int2ShortLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> openInt2ReferenceLinkedMapOf(vararg pairs: Pair<Int, V>): Int2ReferenceMap<V>
    = Int2ReferenceLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region long

fun <V> openLong2ObjLinkedMapOf(vararg pairs: Pair<Long, V>): Long2ObjectMap<V>
    = Long2ObjectLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2BooleanLinkedMapOf(vararg pairs: Pair<Long, Boolean>): Long2BooleanMap
    = Long2BooleanLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2ByteLinkedMapOf(vararg pairs: Pair<Long, Byte>): Long2ByteMap
    = Long2ByteLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2CharLinkedMapOf(vararg pairs: Pair<Long, Char>): Long2CharMap
    = Long2CharLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2DoubleLinkedMapOf(vararg pairs: Pair<Long, Double>): Long2DoubleMap
    = Long2DoubleLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2FloatLinkedMapOf(vararg pairs: Pair<Long, Float>): Long2FloatMap
    = Long2FloatLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2IntLinkedMapOf(vararg pairs: Pair<Long, Int>): Long2IntMap
    = Long2IntLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2LongLinkedMapOf(vararg pairs: Pair<Long, Long>): Long2LongMap
    = Long2LongLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openLong2ShortLinkedMapOf(vararg pairs: Pair<Long, Short>): Long2ShortMap
    = Long2ShortLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> openLong2ReferenceLinkedMapOf(vararg pairs: Pair<Long, V>): Long2ReferenceMap<V>
    = Long2ReferenceLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region short

fun <V> openShort2ObjLinkedMapOf(vararg pairs: Pair<Short, V>): Short2ObjectMap<V>
    = Short2ObjectLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2BooleanLinkedMapOf(vararg pairs: Pair<Short, Boolean>): Short2BooleanMap
    = Short2BooleanLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2ByteLinkedMapOf(vararg pairs: Pair<Short, Byte>): Short2ByteMap
    = Short2ByteLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2CharLinkedMapOf(vararg pairs: Pair<Short, Char>): Short2CharMap
    = Short2CharLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2DoubleLinkedMapOf(vararg pairs: Pair<Short, Double>): Short2DoubleMap
    = Short2DoubleLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2FloatLinkedMapOf(vararg pairs: Pair<Short, Float>): Short2FloatMap
    = Short2FloatLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2IntLinkedMapOf(vararg pairs: Pair<Short, Int>): Short2IntMap
    = Short2IntLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2LongLinkedMapOf(vararg pairs: Pair<Short, Long>): Short2LongMap
    = Short2LongLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun openShort2ShortLinkedMapOf(vararg pairs: Pair<Short, Short>): Short2ShortMap
    = Short2ShortLinkedOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> openShort2ReferenceLinkedMapOf(vararg pairs: Pair<Short, V>): Short2ReferenceMap<V>
    = Short2ReferenceLinkedOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion

// region reference

fun <K, V> openReference2ObjLinkedMapOf(vararg pairs: Pair<K, V>): Reference2ObjectMap<K, V>
    = Reference2ObjectLinkedOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2BooleanLinkedMapOf(vararg pairs: Pair<K, Boolean>): Reference2BooleanMap<K>
    = Reference2BooleanLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2ByteLinkedMapOf(vararg pairs: Pair<K, Byte>): Reference2ByteMap<K>
    = Reference2ByteLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2CharLinkedMapOf(vararg pairs: Pair<K, Char>): Reference2CharMap<K>
    = Reference2CharLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2DoubleLinkedMapOf(vararg pairs: Pair<K, Double>): Reference2DoubleMap<K>
    = Reference2DoubleLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2FloatLinkedMapOf(vararg pairs: Pair<K, Float>): Reference2FloatMap<K>
    = Reference2FloatLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2IntLinkedMapOf(vararg pairs: Pair<K, Int>): Reference2IntMap<K>
    = Reference2IntLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2LongLinkedMapOf(vararg pairs: Pair<K, Long>): Reference2LongMap<K>
    = Reference2LongLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> openReference2ShortLinkedMapOf(vararg pairs: Pair<K, Short>): Reference2ShortMap<K>
    = Reference2ShortLinkedOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> openReference2ReferenceLinkedMapOf(vararg pairs: Pair<K, V>): Reference2ReferenceMap<K, V>
    = Reference2ReferenceLinkedOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

// endregion