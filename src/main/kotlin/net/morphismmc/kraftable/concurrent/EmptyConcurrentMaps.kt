package net.morphismmc.kraftable.concurrent

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentMap

fun <K, V> emptyConcurrentMap(): ConcurrentMap<K, V> = ConcurrentHashMap()