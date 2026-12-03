package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.bytes.ByteCollection
import it.unimi.dsi.fastutil.bytes.ByteIterator
import it.unimi.dsi.fastutil.bytes.ByteIterators
import it.unimi.dsi.fastutil.bytes.ByteList
import it.unimi.dsi.fastutil.bytes.ByteLists
import it.unimi.dsi.fastutil.bytes.ByteSet
import it.unimi.dsi.fastutil.bytes.ByteSets

internal val EmptyByteCollection: ByteCollection = ByteSets.EMPTY_SET

internal val EmptyByteSet: ByteSet = ByteSets.EMPTY_SET

internal val EmptyByteList: ByteList = ByteLists.EMPTY_LIST

internal val EmptyByteIterator: ByteIterator = ByteIterators.EMPTY_ITERATOR