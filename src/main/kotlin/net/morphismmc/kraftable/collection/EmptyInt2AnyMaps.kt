package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.ints.Int2BooleanMap
import it.unimi.dsi.fastutil.ints.Int2BooleanMaps
import it.unimi.dsi.fastutil.ints.Int2ByteMap
import it.unimi.dsi.fastutil.ints.Int2ByteMaps
import it.unimi.dsi.fastutil.ints.Int2CharMap
import it.unimi.dsi.fastutil.ints.Int2CharMaps
import it.unimi.dsi.fastutil.ints.Int2DoubleMap
import it.unimi.dsi.fastutil.ints.Int2DoubleMaps
import it.unimi.dsi.fastutil.ints.Int2FloatMap
import it.unimi.dsi.fastutil.ints.Int2FloatMaps
import it.unimi.dsi.fastutil.ints.Int2IntMap
import it.unimi.dsi.fastutil.ints.Int2IntMaps
import it.unimi.dsi.fastutil.ints.Int2LongMap
import it.unimi.dsi.fastutil.ints.Int2LongMaps
import it.unimi.dsi.fastutil.ints.Int2ObjectMap
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps
import it.unimi.dsi.fastutil.ints.Int2ReferenceMap
import it.unimi.dsi.fastutil.ints.Int2ReferenceMaps
import it.unimi.dsi.fastutil.ints.Int2ShortMap
import it.unimi.dsi.fastutil.ints.Int2ShortMaps

internal val EmptyInt2ObjectMap: Int2ObjectMap<Nothing> = Int2ObjectMaps.emptyMap()

internal val EmptyInt2BooleanMap: Int2BooleanMap = Int2BooleanMaps.EMPTY_MAP

internal val EmptyInt2ByteMap: Int2ByteMap = Int2ByteMaps.EMPTY_MAP

internal val EmptyInt2CharMap: Int2CharMap = Int2CharMaps.EMPTY_MAP

internal val EmptyInt2DoubleMap: Int2DoubleMap = Int2DoubleMaps.EMPTY_MAP

internal val EmptyInt2FloatMap: Int2FloatMap = Int2FloatMaps.EMPTY_MAP

internal val EmptyInt2IntMap: Int2IntMap = Int2IntMaps.EMPTY_MAP

internal val EmptyInt2LongMap: Int2LongMap = Int2LongMaps.EMPTY_MAP

internal val EmptyInt2ShortMap: Int2ShortMap = Int2ShortMaps.EMPTY_MAP

internal val EmptyInt2ReferenceMap: Int2ReferenceMap<Nothing> = Int2ReferenceMaps.emptyMap()