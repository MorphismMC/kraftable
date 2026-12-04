package net.morphismmc.kraftable.collection

import com.google.common.collect.BiMap
import com.google.common.collect.ImmutableBiMap
import com.google.common.collect.ImmutableList
import com.google.common.collect.ImmutableListMultimap
import com.google.common.collect.ImmutableMap
import com.google.common.collect.ImmutableMultimap
import com.google.common.collect.ImmutableMultiset
import com.google.common.collect.ImmutableSet
import com.google.common.collect.ImmutableSetMultimap

internal val EmptyBiMap: BiMap<Any?, Nothing> = ImmutableBiMap.of()

internal val EmptyImmutableList: ImmutableList<Nothing> = ImmutableList.of()

internal val EmptyImmutableSet: ImmutableSet<Nothing> = ImmutableSet.of()

internal val EmptyImmutableMap: ImmutableMap<Any?, Nothing> = ImmutableMap.of()

internal val EmptyImmutableBiMap: ImmutableBiMap<Any?, Nothing> = ImmutableBiMap.of()

internal val EmptyImmutableMultiset: ImmutableMultiset<Nothing> = ImmutableMultiset.of()

internal val EmptyImmutableMultimap: ImmutableMultimap<Any?, Nothing> = ImmutableMultimap.of()

internal val EmptyImmutableListMultimap: ImmutableListMultimap<Any?, Nothing> = ImmutableListMultimap.of()

internal val EmptyImmutableSetMultimap: ImmutableSetMultimap<Any?, Nothing> = ImmutableSetMultimap.of()
