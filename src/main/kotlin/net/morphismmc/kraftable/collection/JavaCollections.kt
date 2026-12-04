package net.morphismmc.kraftable.collection

import java.util.TreeMap
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentMap

// region empty

fun <K, V> emptyTreeMap(): TreeMap<K, V> = TreeMap()

fun <K, V> emptyConcurrentMap(): ConcurrentMap<K, V> = ConcurrentHashMap()

// endregion

// region instance

fun <K, V> treeMapOf(vararg pairs: Pair<K, V>): TreeMap<K, V> = TreeMap<K, V>().apply {
    pairs.forEach { put(it.first, it.second) }
}

fun <K, V> treeMapOf(comparator: Comparator<in K>): TreeMap<K, V> = TreeMap(comparator)

fun <K, V> treeMapOf(map: Map<K, V>): TreeMap<K, V> = TreeMap(map)

fun <K, V> concurrentMapOf(vararg pairs: Pair<K, V>): ConcurrentMap<K, V>
    = emptyConcurrentMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> concurrentMapOf(map: Map<K, V>): ConcurrentMap<K, V> = ConcurrentHashMap(map)

// endregion

// region conversion

fun <K, V> Map<K, V>.toTreeMap(): TreeMap<K, V> = treeMapOf(this)

fun <K, V> Map<K, V>.toConcurrentMap(): ConcurrentMap<K, V> = concurrentMapOf(this)

// endregion