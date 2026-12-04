package net.morphismmc.kraftable.concurrent

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentMap

fun <K, V> concurrentMapOf(vararg pairs: Pair<K, V>): ConcurrentMap<K, V>
        = emptyConcurrentMap<K, V>().apply { pairs.forEach { put(it.first, it.second) } }

fun <K, V> concurrentMapOf(map: Map<K, V>): ConcurrentMap<K, V> = ConcurrentHashMap(map)

fun <K, V> Map<K, V>.toConcurrentMap(): ConcurrentMap<K, V> = concurrentMapOf(this)