@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import com.google.common.collect.ArrayListMultimap
import com.google.common.collect.BiMap
import com.google.common.collect.HashBiMap
import com.google.common.collect.HashMultimap
import com.google.common.collect.HashMultiset
import com.google.common.collect.ImmutableBiMap
import com.google.common.collect.ImmutableList
import com.google.common.collect.ImmutableListMultimap
import com.google.common.collect.ImmutableMap
import com.google.common.collect.ImmutableMultimap
import com.google.common.collect.ImmutableMultiset
import com.google.common.collect.ImmutableSet
import com.google.common.collect.ImmutableSetMultimap
import com.google.common.collect.LinkedHashMultimap
import com.google.common.collect.LinkedHashMultiset
import com.google.common.collect.ListMultimap
import com.google.common.collect.Multimap
import com.google.common.collect.Multiset
import com.google.common.collect.SetMultimap

// region empty

fun <K, V> emptyBiMap(): BiMap<K, V> = EmptyBiMap as BiMap<K, V>

fun <E> emptyImmutableList(): ImmutableList<E> = EmptyImmutableList as ImmutableList<E>

fun <E> emptyImmutableSet(): ImmutableSet<E> = EmptyImmutableSet as ImmutableSet<E>

fun <K, V> emptyImmutableMap(): ImmutableMap<K, V> = EmptyImmutableMap as ImmutableMap<K, V>

fun <K, V> emptyImmutableBiMap(): ImmutableBiMap<K, V> = EmptyImmutableBiMap as ImmutableBiMap<K, V>

fun <E> emptyImmutableMultiset(): ImmutableMultiset<E> = EmptyImmutableMultiset as ImmutableMultiset<E>

fun <K, V> emptyImmutableMultimap(): ImmutableMultimap<K, V> = EmptyImmutableMultimap as ImmutableMultimap<K, V>

fun <K, V> emptyImmutableListMultimap(): ImmutableListMultimap<K, V> = EmptyImmutableListMultimap as ImmutableListMultimap<K, V>

fun <K, V> emptyImmutableSetMultimap(): ImmutableSetMultimap<K, V> = EmptyImmutableSetMultimap as ImmutableSetMultimap<K, V>

// endregion

// region mutable

fun <K : Any, V : Any> hashBiMapOf(vararg pairs: Pair<K, V>): BiMap<K, V> = HashBiMap.create<K, V>().also {
    pairs.forEach { pair -> it.put(pair.first, pair.second) }
}

fun <K : Any, V : Any> hashMultimapOf(vararg pairs: Pair<K, V>): SetMultimap<K, V> = HashMultimap.create<K, V>().also {
    pairs.forEach { pair -> it.put(pair.first, pair.second) }
}

fun <K : Any, V : Any> linkedHashMultimapOf(vararg pairs: Pair<K, V>): SetMultimap<K, V>
    = LinkedHashMultimap.create<K, V>().also { pairs.forEach { pair -> it.put(pair.first, pair.second) } }

fun <K : Any, V : Any> arrayListMultimapOf(vararg pairs: Pair<K, V>): ListMultimap<K, V>
    = ArrayListMultimap.create<K, V>().also { pairs.forEach { pair -> it.put(pair.first, pair.second) } }

fun <E : Any> hashMultisetOf(vararg elements: E): Multiset<E> = HashMultiset.create<E>().also {
    elements.forEach { element -> it.add(element) }
}

fun <E : Any> linkedHashMultisetOf(vararg elements: E): Multiset<E> = LinkedHashMultiset.create<E>().also {
    elements.forEach { element -> it.add(element) }
}

// endregion

// region immutable

fun <E : Any> immutableListOf(vararg elements: E): ImmutableList<E> = ImmutableList.copyOf(elements)

fun <E : Any> immutableSetOf(vararg elements: E): ImmutableSet<E> = ImmutableSet.copyOf(elements)

fun <K : Any, V : Any> immutableMapOf(vararg pairs: Pair<K, V>): ImmutableMap<K, V>
    = ImmutableMap.builder<K, V>().also { pairs.forEach { pair -> it.put(pair.first, pair.second) } }.build()

fun <K : Any, V : Any> immutableBiMapOf(vararg pairs: Pair<K, V>): ImmutableBiMap<K, V>
    = ImmutableBiMap.builder<K, V>().also { pairs.forEach { pair -> it.put(pair.first, pair.second) } }.build()

fun <E : Any> immutableMultisetOf(vararg elements: E): ImmutableMultiset<E> = ImmutableMultiset.builder<E>().also {
    elements.forEach { element -> it.add(element) }
}.build()

fun <K : Any, V : Any> immutableMultimapOf(vararg pairs: Pair<K, V>): ImmutableMultimap<K, V>
    = ImmutableMultimap.builder<K, V>().also { pairs.forEach { pair -> it.put(pair.first, pair.second) } }.build()

fun <K : Any, V : Any> immutableListMultimapOf(vararg pairs: Pair<K, V>): ImmutableListMultimap<K, V>
    = ImmutableListMultimap.builder<K, V>().also { pairs.forEach { pair -> it.put(pair.first, pair.second) } }.build()

fun <K : Any, V : Any> immutableSetMultimapOf(vararg pairs: Pair<K, V>): ImmutableSetMultimap<K, V>
    = ImmutableSetMultimap.builder<K, V>().also { pairs.forEach { pair -> it.put(pair.first, pair.second) } }.build()

// endregion

// region conversions

fun <E : Any> Iterable<E>.toImmutableList(): ImmutableList<E> = ImmutableList.copyOf(this)

fun <E : Any> Iterable<E>.toImmutableSet(): ImmutableSet<E> = ImmutableSet.copyOf(this)

fun <E : Any> Iterable<E>.toImmutableMultiset(): ImmutableMultiset<E> = ImmutableMultiset.copyOf(this)

fun <K : Any, V : Any> Map<K, V>.toImmutableMap(): ImmutableMap<K, V> = ImmutableMap.copyOf(this)

fun <K : Any, V : Any> Map<K, V>.toImmutableBiMap(): ImmutableBiMap<K, V> = ImmutableBiMap.copyOf(this)

fun <K : Any, V : Any> Multimap<K, V>.toImmutableMultimap(): ImmutableMultimap<K, V> = ImmutableMultimap.copyOf(this)

// endregion