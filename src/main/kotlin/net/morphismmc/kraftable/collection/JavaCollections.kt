package net.morphismmc.kraftable.collection

import java.util.TreeMap

// region empty

fun <K, V> emptyTreeMap(): TreeMap<K, V> = TreeMap()

// endregion

// region instance

fun <K, V> treeMapOf(vararg pairs: Pair<K, V>): TreeMap<K, V> = TreeMap<K, V>().apply {
    pairs.forEach { put(it.first, it.second) }
}

fun <K, V> treeMapOf(comparator: Comparator<in K>): TreeMap<K, V> = TreeMap(comparator)

fun <K, V> treeMapOf(map: Map<K, V>): TreeMap<K, V> = TreeMap(map)

// endregion

// region conversion

fun <K, V> Map<K, V>.toTreeMap(): TreeMap<K, V> = treeMapOf(this)

// endregion