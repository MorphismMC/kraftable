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

fun <K, V> openHashMapOf(vararg pairs: Pair<K, V>): Object2ObjectMap<K, V>
    = Object2ObjectOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> openHashMapOf(map: Map<K, V>): Object2ObjectMap<K, V>
    = Object2ObjectOpenHashMap<K, V>(map)

fun <K> obj2BooleanOpenHashMapOf(vararg pairs: Pair<K, Boolean>): Object2BooleanMap<K>
    = Object2BooleanOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2BooleanOpenHashMapOf(map: Map<K, Boolean>): Object2BooleanMap<K>
    = Object2BooleanOpenHashMap<K>(map)

fun <K> obj2ByteOpenHashMapOf(vararg pairs: Pair<K, Byte>): Object2ByteMap<K>
    = Object2ByteOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2ByteOpenHashMapOf(map: Map<K, Byte>): Object2ByteMap<K>
    = Object2ByteOpenHashMap<K>(map)

fun <K> obj2CharOpenHashMapOf(vararg pairs: Pair<K, Char>): Object2CharMap<K>
    = Object2CharOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2CharOpenHashMapOf(map: Map<K, Char>): Object2CharMap<K>
    = Object2CharOpenHashMap<K>(map)

fun <K> obj2DoubleOpenHashMapOf(vararg pairs: Pair<K, Double>): Object2DoubleMap<K>
    = Object2DoubleOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2DoubleOpenHashMapOf(map: Map<K, Double>): Object2DoubleMap<K>
    = Object2DoubleOpenHashMap<K>(map)

fun <K> obj2FloatOpenHashMapOf(vararg pairs: Pair<K, Float>): Object2FloatMap<K>
    = Object2FloatOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2FloatOpenHashMapOf(map: Map<K, Float>): Object2FloatMap<K>
    = Object2FloatOpenHashMap<K>(map)

fun <K> obj2IntOpenHashMapOf(vararg pairs: Pair<K, Int>): Object2IntMap<K>
    = Object2IntOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2IntOpenHashMapOf(map: Map<K, Int>): Object2IntMap<K>
    = Object2IntOpenHashMap<K>(map)

fun <K> obj2LongOpenHashMapOf(vararg pairs: Pair<K, Long>): Object2LongMap<K>
    = Object2LongOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2LongOpenHashMapOf(map: Map<K, Long>): Object2LongMap<K>
    = Object2LongOpenHashMap<K>(map)

fun <K> obj2ShortOpenHashMapOf(vararg pairs: Pair<K, Short>): Object2ShortMap<K>
    = Object2ShortOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> obj2ShortOpenHashMapOf(map: Map<K, Short>): Object2ShortMap<K>
    = Object2ShortOpenHashMap<K>(map)

fun <K, V> obj2ReferenceOpenHashMapOf(vararg pairs: Pair<K, V>): Object2ReferenceMap<K, V>
    = Object2ReferenceOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> obj2ReferenceOpenHashMapOf(map: Map<K, V>): Object2ReferenceMap<K, V>
    = Object2ReferenceOpenHashMap<K, V>(map)

// endregion

// region byte

fun <V> byte2ObjOpenHashMapOf(vararg pairs: Pair<Byte, V>): Byte2ObjectMap<V>
    = Byte2ObjectOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> byte2ObjOpenHashMapOf(map: Map<Byte, V>): Byte2ObjectMap<V>
    = Byte2ObjectOpenHashMap<V>(map)

fun byte2BooleanOpenHashMapOf(vararg pairs: Pair<Byte, Boolean>): Byte2BooleanMap
    = Byte2BooleanOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2BooleanOpenHashMapOf(map: Map<Byte, Boolean>): Byte2BooleanMap
    = Byte2BooleanOpenHashMap(map)

fun byte2ByteOpenHashMapOf(vararg pairs: Pair<Byte, Byte>): Byte2ByteMap
    = Byte2ByteOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2ByteOpenHashMapOf(map: Map<Byte, Byte>): Byte2ByteMap
    = Byte2ByteOpenHashMap(map)

fun byte2CharOpenHashMapOf(vararg pairs: Pair<Byte, Char>): Byte2CharMap
    = Byte2CharOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2CharOpenHashMapOf(map: Map<Byte, Char>): Byte2CharMap
    = Byte2CharOpenHashMap(map)

fun byte2DoubleOpenHashMapOf(vararg pairs: Pair<Byte, Double>): Byte2DoubleMap
    = Byte2DoubleOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2DoubleOpenHashMapOf(map: Map<Byte, Double>): Byte2DoubleMap
    = Byte2DoubleOpenHashMap(map)

fun byte2FloatOpenHashMapOf(vararg pairs: Pair<Byte, Float>): Byte2FloatMap
    = Byte2FloatOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2FloatOpenHashMapOf(map: Map<Byte, Float>): Byte2FloatMap
    = Byte2FloatOpenHashMap(map)

fun byte2IntOpenHashMapOf(vararg pairs: Pair<Byte, Int>): Byte2IntMap
    = Byte2IntOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2IntOpenHashMapOf(map: Map<Byte, Int>): Byte2IntMap
    = Byte2IntOpenHashMap(map)

fun byte2LongOpenHashMapOf(vararg pairs: Pair<Byte, Long>): Byte2LongMap
    = Byte2LongOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2LongOpenHashMapOf(map: Map<Byte, Long>): Byte2LongMap
    = Byte2LongOpenHashMap(map)

fun byte2ShortOpenHashMapOf(vararg pairs: Pair<Byte, Short>): Byte2ShortMap
    = Byte2ShortOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun byte2ShortOpenHashMapOf(map: Map<Byte, Short>): Byte2ShortMap
    = Byte2ShortOpenHashMap(map)

fun <V> byte2ReferenceOpenHashMapOf(vararg pairs: Pair<Byte, V>): Byte2ReferenceMap<V>
    = Byte2ReferenceOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> byte2ReferenceOpenHashMapOf(map: Map<Byte, V>): Byte2ReferenceMap<V>
    = Byte2ReferenceOpenHashMap<V>(map)

// endregion

// region char

fun <V> char2ObjOpenHashMapOf(vararg pairs: Pair<Char, V>): Char2ObjectMap<V>
    = Char2ObjectOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> char2ObjOpenHashMapOf(map: Map<Char, V>): Char2ObjectMap<V>
    = Char2ObjectOpenHashMap<V>(map)

fun char2BooleanOpenHashMapOf(vararg pairs: Pair<Char, Boolean>): Char2BooleanMap
    = Char2BooleanOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2BooleanOpenHashMapOf(map: Map<Char, Boolean>): Char2BooleanMap
    = Char2BooleanOpenHashMap(map)

fun char2ByteOpenHashMapOf(vararg pairs: Pair<Char, Byte>): Char2ByteMap
    = Char2ByteOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2ByteOpenHashMapOf(map: Map<Char, Byte>): Char2ByteMap
    = Char2ByteOpenHashMap(map)

fun char2CharOpenHashMapOf(vararg pairs: Pair<Char, Char>): Char2CharMap
    = Char2CharOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2CharOpenHashMapOf(map: Map<Char, Char>): Char2CharMap
    = Char2CharOpenHashMap(map)

fun char2DoubleOpenHashMapOf(vararg pairs: Pair<Char, Double>): Char2DoubleMap
    = Char2DoubleOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2DoubleOpenHashMapOf(map: Map<Char, Double>): Char2DoubleMap
    = Char2DoubleOpenHashMap(map)

fun char2FloatOpenHashMapOf(vararg pairs: Pair<Char, Float>): Char2FloatMap
    = Char2FloatOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2FloatOpenHashMapOf(map: Map<Char, Float>): Char2FloatMap
    = Char2FloatOpenHashMap(map)

fun char2IntOpenHashMapOf(vararg pairs: Pair<Char, Int>): Char2IntMap
    = Char2IntOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2IntOpenHashMapOf(map: Map<Char, Int>): Char2IntMap
    = Char2IntOpenHashMap(map)

fun char2LongOpenHashMapOf(vararg pairs: Pair<Char, Long>): Char2LongMap
    = Char2LongOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2LongOpenHashMapOf(map: Map<Char, Long>): Char2LongMap
    = Char2LongOpenHashMap(map)

fun char2ShortOpenHashMapOf(vararg pairs: Pair<Char, Short>): Char2ShortMap
    = Char2ShortOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun char2ShortOpenHashMapOf(map: Map<Char, Short>): Char2ShortMap
    = Char2ShortOpenHashMap(map)

fun <V> char2ReferenceOpenHashMapOf(vararg pairs: Pair<Char, V>): Char2ReferenceMap<V>
    = Char2ReferenceOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> char2ReferenceOpenHashMapOf(map: Map<Char, V>): Char2ReferenceMap<V>
    = Char2ReferenceOpenHashMap<V>(map)

// endregion

// region double

fun <V> double2ObjOpenHashMapOf(vararg pairs: Pair<Double, V>): Double2ObjectMap<V>
    = Double2ObjectOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> double2ObjOpenHashMapOf(map: Map<Double, V>): Double2ObjectMap<V>
    = Double2ObjectOpenHashMap<V>(map)

fun double2BooleanOpenHashMapOf(vararg pairs: Pair<Double, Boolean>): Double2BooleanMap
    = Double2BooleanOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2BooleanOpenHashMapOf(map: Map<Double, Boolean>): Double2BooleanMap
    = Double2BooleanOpenHashMap(map)

fun double2ByteOpenHashMapOf(vararg pairs: Pair<Double, Byte>): Double2ByteMap
    = Double2ByteOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2ByteOpenHashMapOf(map: Map<Double, Byte>): Double2ByteMap
    = Double2ByteOpenHashMap(map)

fun double2CharOpenHashMapOf(vararg pairs: Pair<Double, Char>): Double2CharMap
    = Double2CharOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2CharOpenHashMapOf(map: Map<Double, Char>): Double2CharMap
    = Double2CharOpenHashMap(map)

fun double2DoubleOpenHashMapOf(vararg pairs: Pair<Double, Double>): Double2DoubleMap
    = Double2DoubleOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2DoubleOpenHashMapOf(map: Map<Double, Double>): Double2DoubleMap
    = Double2DoubleOpenHashMap(map)

fun double2FloatOpenHashMapOf(vararg pairs: Pair<Double, Float>): Double2FloatMap
    = Double2FloatOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2FloatOpenHashMapOf(map: Map<Double, Float>): Double2FloatMap
    = Double2FloatOpenHashMap(map)

fun double2IntOpenHashMapOf(vararg pairs: Pair<Double, Int>): Double2IntMap
    = Double2IntOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2IntOpenHashMapOf(map: Map<Double, Int>): Double2IntMap
    = Double2IntOpenHashMap(map)

fun double2LongOpenHashMapOf(vararg pairs: Pair<Double, Long>): Double2LongMap
    = Double2LongOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2LongOpenHashMapOf(map: Map<Double, Long>): Double2LongMap
    = Double2LongOpenHashMap(map)

fun double2ShortOpenHashMapOf(vararg pairs: Pair<Double, Short>): Double2ShortMap
    = Double2ShortOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun double2ShortOpenHashMapOf(map: Map<Double, Short>): Double2ShortMap
    = Double2ShortOpenHashMap(map)

fun <V> double2ReferenceOpenHashMapOf(vararg pairs: Pair<Double, V>): Double2ReferenceMap<V>
    = Double2ReferenceOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> double2ReferenceOpenHashMapOf(map: Map<Double, V>): Double2ReferenceMap<V>
    = Double2ReferenceOpenHashMap<V>(map)

// endregion

// region float

fun <V> float2ObjOpenHashMapOf(vararg pairs: Pair<Float, V>): Float2ObjectMap<V>
    = Float2ObjectOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> float2ObjOpenHashMapOf(map: Map<Float, V>): Float2ObjectMap<V>
    = Float2ObjectOpenHashMap<V>(map)

fun float2BooleanOpenHashMapOf(vararg pairs: Pair<Float, Boolean>): Float2BooleanMap
    = Float2BooleanOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2BooleanOpenHashMapOf(map: Map<Float, Boolean>): Float2BooleanMap
    = Float2BooleanOpenHashMap(map)

fun float2ByteOpenHashMapOf(vararg pairs: Pair<Float, Byte>): Float2ByteMap
    = Float2ByteOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2ByteOpenHashMapOf(map: Map<Float, Byte>): Float2ByteMap
    = Float2ByteOpenHashMap(map)

fun float2CharOpenHashMapOf(vararg pairs: Pair<Float, Char>): Float2CharMap
    = Float2CharOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2CharOpenHashMapOf(map: Map<Float, Char>): Float2CharMap
    = Float2CharOpenHashMap(map)

fun float2DoubleOpenHashMapOf(vararg pairs: Pair<Float, Double>): Float2DoubleMap
    = Float2DoubleOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2DoubleOpenHashMapOf(map: Map<Float, Double>): Float2DoubleMap
    = Float2DoubleOpenHashMap(map)

fun float2FloatOpenHashMapOf(vararg pairs: Pair<Float, Float>): Float2FloatMap
    = Float2FloatOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2FloatOpenHashMapOf(map: Map<Float, Float>): Float2FloatMap
    = Float2FloatOpenHashMap(map)

fun float2IntOpenHashMapOf(vararg pairs: Pair<Float, Int>): Float2IntMap
    = Float2IntOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2IntOpenHashMapOf(map: Map<Float, Int>): Float2IntMap
    = Float2IntOpenHashMap(map)

fun float2LongOpenHashMapOf(vararg pairs: Pair<Float, Long>): Float2LongMap
    = Float2LongOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2LongOpenHashMapOf(map: Map<Float, Long>): Float2LongMap
    = Float2LongOpenHashMap(map)

fun float2ShortOpenHashMapOf(vararg pairs: Pair<Float, Short>): Float2ShortMap
    = Float2ShortOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun float2ShortOpenHashMapOf(map: Map<Float, Short>): Float2ShortMap
    = Float2ShortOpenHashMap(map)

fun <V> float2ReferenceOpenHashMapOf(vararg pairs: Pair<Float, V>): Float2ReferenceMap<V>
    = Float2ReferenceOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> float2ReferenceOpenHashMapOf(map: Map<Float, V>): Float2ReferenceMap<V>
    = Float2ReferenceOpenHashMap<V>(map)

// endregion

// region int

fun <V> int2ObjOpenHashMapOf(vararg pairs: Pair<Int, V>): Int2ObjectMap<V>
    = Int2ObjectOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> int2ObjOpenHashMapOf(map: Map<Int, V>): Int2ObjectMap<V>
    = Int2ObjectOpenHashMap<V>(map)

fun int2BooleanOpenHashMapOf(vararg pairs: Pair<Int, Boolean>): Int2BooleanMap
    = Int2BooleanOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2BooleanOpenHashMapOf(map: Map<Int, Boolean>): Int2BooleanMap
    = Int2BooleanOpenHashMap(map)

fun int2ByteOpenHashMapOf(vararg pairs: Pair<Int, Byte>): Int2ByteMap
    = Int2ByteOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2ByteOpenHashMapOf(map: Map<Int, Byte>): Int2ByteMap
    = Int2ByteOpenHashMap(map)

fun int2CharOpenHashMapOf(vararg pairs: Pair<Int, Char>): Int2CharMap
    = Int2CharOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2CharOpenHashMapOf(map: Map<Int, Char>): Int2CharMap
    = Int2CharOpenHashMap(map)

fun int2DoubleOpenHashMapOf(vararg pairs: Pair<Int, Double>): Int2DoubleMap
    = Int2DoubleOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2DoubleOpenHashMapOf(map: Map<Int, Double>): Int2DoubleMap
    = Int2DoubleOpenHashMap(map)

fun int2FloatOpenHashMapOf(vararg pairs: Pair<Int, Float>): Int2FloatMap
    = Int2FloatOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2FloatOpenHashMapOf(map: Map<Int, Float>): Int2FloatMap
    = Int2FloatOpenHashMap(map)

fun int2IntOpenHashMapOf(vararg pairs: Pair<Int, Int>): Int2IntMap
    = Int2IntOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2IntOpenHashMapOf(map: Map<Int, Int>): Int2IntMap
    = Int2IntOpenHashMap(map)

fun int2LongOpenHashMapOf(vararg pairs: Pair<Int, Long>): Int2LongMap
    = Int2LongOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2LongOpenHashMapOf(map: Map<Int, Long>): Int2LongMap
    = Int2LongOpenHashMap(map)

fun int2ShortOpenHashMapOf(vararg pairs: Pair<Int, Short>): Int2ShortMap
    = Int2ShortOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun int2ShortOpenHashMapOf(map: Map<Int, Short>): Int2ShortMap
    = Int2ShortOpenHashMap(map)

fun <V> int2ReferenceOpenHashMapOf(vararg pairs: Pair<Int, V>): Int2ReferenceMap<V>
    = Int2ReferenceOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> int2ReferenceOpenHashMapOf(map: Map<Int, V>): Int2ReferenceMap<V>
    = Int2ReferenceOpenHashMap<V>(map)

// endregion

// region long

fun <V> long2ObjOpenHashMapOf(vararg pairs: Pair<Long, V>): Long2ObjectMap<V>
    = Long2ObjectOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> long2ObjOpenHashMapOf(map: Map<Long, V>): Long2ObjectMap<V>
    = Long2ObjectOpenHashMap<V>(map)

fun long2BooleanOpenHashMapOf(vararg pairs: Pair<Long, Boolean>): Long2BooleanMap
    = Long2BooleanOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2BooleanOpenHashMapOf(map: Map<Long, Boolean>): Long2BooleanMap
    = Long2BooleanOpenHashMap(map)

fun long2ByteOpenHashMapOf(vararg pairs: Pair<Long, Byte>): Long2ByteMap
    = Long2ByteOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2ByteOpenHashMapOf(map: Map<Long, Byte>): Long2ByteMap
    = Long2ByteOpenHashMap(map)

fun long2CharOpenHashMapOf(vararg pairs: Pair<Long, Char>): Long2CharMap
    = Long2CharOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2CharOpenHashMapOf(map: Map<Long, Char>): Long2CharMap
    = Long2CharOpenHashMap(map)

fun long2DoubleOpenHashMapOf(vararg pairs: Pair<Long, Double>): Long2DoubleMap
    = Long2DoubleOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2DoubleOpenHashMapOf(map: Map<Long, Double>): Long2DoubleMap
    = Long2DoubleOpenHashMap(map)

fun long2FloatOpenHashMapOf(vararg pairs: Pair<Long, Float>): Long2FloatMap
    = Long2FloatOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2FloatOpenHashMapOf(map: Map<Long, Float>): Long2FloatMap
    = Long2FloatOpenHashMap(map)

fun long2IntOpenHashMapOf(vararg pairs: Pair<Long, Int>): Long2IntMap
    = Long2IntOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2IntOpenHashMapOf(map: Map<Long, Int>): Long2IntMap
    = Long2IntOpenHashMap(map)

fun long2LongOpenHashMapOf(vararg pairs: Pair<Long, Long>): Long2LongMap
    = Long2LongOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2LongOpenHashMapOf(map: Map<Long, Long>): Long2LongMap
    = Long2LongOpenHashMap(map)

fun long2ShortOpenHashMapOf(vararg pairs: Pair<Long, Short>): Long2ShortMap
    = Long2ShortOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun long2ShortOpenHashMapOf(map: Map<Long, Short>): Long2ShortMap
    = Long2ShortOpenHashMap(map)

fun <V> long2ReferenceOpenHashMapOf(vararg pairs: Pair<Long, V>): Long2ReferenceMap<V>
    = Long2ReferenceOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> long2ReferenceOpenHashMapOf(map: Map<Long, V>): Long2ReferenceMap<V>
    = Long2ReferenceOpenHashMap<V>(map)

// endregion

// region short

fun <V> short2ObjOpenHashMapOf(vararg pairs: Pair<Short, V>): Short2ObjectMap<V>
    = Short2ObjectOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> short2ObjOpenHashMapOf(map: Map<Short, V>): Short2ObjectMap<V>
    = Short2ObjectOpenHashMap<V>(map)

fun short2BooleanOpenHashMapOf(vararg pairs: Pair<Short, Boolean>): Short2BooleanMap
    = Short2BooleanOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2BooleanOpenHashMapOf(map: Map<Short, Boolean>): Short2BooleanMap
    = Short2BooleanOpenHashMap(map)

fun short2ByteOpenHashMapOf(vararg pairs: Pair<Short, Byte>): Short2ByteMap
    = Short2ByteOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2ByteOpenHashMapOf(map: Map<Short, Byte>): Short2ByteMap
    = Short2ByteOpenHashMap(map)

fun short2CharOpenHashMapOf(vararg pairs: Pair<Short, Char>): Short2CharMap
    = Short2CharOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2CharOpenHashMapOf(map: Map<Short, Char>): Short2CharMap
    = Short2CharOpenHashMap(map)

fun short2DoubleOpenHashMapOf(vararg pairs: Pair<Short, Double>): Short2DoubleMap
    = Short2DoubleOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2DoubleOpenHashMapOf(map: Map<Short, Double>): Short2DoubleMap
    = Short2DoubleOpenHashMap(map)

fun short2FloatOpenHashMapOf(vararg pairs: Pair<Short, Float>): Short2FloatMap
    = Short2FloatOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2FloatOpenHashMapOf(map: Map<Short, Float>): Short2FloatMap
    = Short2FloatOpenHashMap(map)

fun short2IntOpenHashMapOf(vararg pairs: Pair<Short, Int>): Short2IntMap
    = Short2IntOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2IntOpenHashMapOf(map: Map<Short, Int>): Short2IntMap
    = Short2IntOpenHashMap(map)

fun short2LongOpenHashMapOf(vararg pairs: Pair<Short, Long>): Short2LongMap
    = Short2LongOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2LongOpenHashMapOf(map: Map<Short, Long>): Short2LongMap
    = Short2LongOpenHashMap(map)

fun short2ShortOpenHashMapOf(vararg pairs: Pair<Short, Short>): Short2ShortMap
    = Short2ShortOpenHashMap().apply { pairs.forEach { put(it.first, it.second) } }

fun short2ShortOpenHashMapOf(map: Map<Short, Short>): Short2ShortMap
    = Short2ShortOpenHashMap(map)

fun <V> short2ReferenceOpenHashMapOf(vararg pairs: Pair<Short, V>): Short2ReferenceMap<V>
    = Short2ReferenceOpenHashMap<V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <V> short2ReferenceOpenHashMapOf(map: Map<Short, V>): Short2ReferenceMap<V>
    = Short2ReferenceOpenHashMap<V>(map)

// endregion

// region reference

fun <K, V> reference2ObjOpenHashMapOf(vararg pairs: Pair<K, V>): Reference2ObjectMap<K, V>
    = Reference2ObjectOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> reference2ObjOpenHashMapOf(map: Map<K, V>): Reference2ObjectMap<K, V>
    = Reference2ObjectOpenHashMap<K, V>(map)

fun <K> reference2BooleanOpenHashMapOf(vararg pairs: Pair<K, Boolean>): Reference2BooleanMap<K>
    = Reference2BooleanOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2BooleanOpenHashMapOf(map: Map<K, Boolean>): Reference2BooleanMap<K>
    = Reference2BooleanOpenHashMap<K>(map)

fun <K> reference2ByteOpenHashMapOf(vararg pairs: Pair<K, Byte>): Reference2ByteMap<K>
    = Reference2ByteOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2ByteOpenHashMapOf(map: Map<K, Byte>): Reference2ByteMap<K>
    = Reference2ByteOpenHashMap<K>(map)

fun <K> reference2CharOpenHashMapOf(vararg pairs: Pair<K, Char>): Reference2CharMap<K>
    = Reference2CharOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2CharOpenHashMapOf(map: Map<K, Char>): Reference2CharMap<K>
    = Reference2CharOpenHashMap<K>(map)

fun <K> reference2DoubleOpenHashMapOf(vararg pairs: Pair<K, Double>): Reference2DoubleMap<K>
    = Reference2DoubleOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2DoubleOpenHashMapOf(map: Map<K, Double>): Reference2DoubleMap<K>
    = Reference2DoubleOpenHashMap<K>(map)

fun <K> reference2FloatOpenHashMapOf(vararg pairs: Pair<K, Float>): Reference2FloatMap<K>
    = Reference2FloatOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2FloatOpenHashMapOf(map: Map<K, Float>): Reference2FloatMap<K>
    = Reference2FloatOpenHashMap<K>(map)

fun <K> reference2IntOpenHashMapOf(vararg pairs: Pair<K, Int>): Reference2IntMap<K>
    = Reference2IntOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2IntOpenHashMapOf(map: Map<K, Int>): Reference2IntMap<K>
    = Reference2IntOpenHashMap<K>(map)

fun <K> reference2LongOpenHashMapOf(vararg pairs: Pair<K, Long>): Reference2LongMap<K>
    = Reference2LongOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2LongOpenHashMapOf(map: Map<K, Long>): Reference2LongMap<K>
    = Reference2LongOpenHashMap<K>(map)

fun <K> reference2ShortOpenHashMapOf(vararg pairs: Pair<K, Short>): Reference2ShortMap<K>
    = Reference2ShortOpenHashMap<K>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K> reference2ShortOpenHashMapOf(map: Map<K, Short>): Reference2ShortMap<K>
    = Reference2ShortOpenHashMap<K>(map)

fun <K, V> reference2ReferenceOpenHashMapOf(vararg pairs: Pair<K, V>): Reference2ReferenceMap<K, V>
    = Reference2ReferenceOpenHashMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> reference2ReferenceOpenHashMapOf(map: Map<K, V>): Reference2ReferenceMap<K, V>
    = Reference2ReferenceOpenHashMap<K, V>(map)

// endregion