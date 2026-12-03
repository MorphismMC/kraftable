@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.objects.ObjectCollection
import it.unimi.dsi.fastutil.objects.ObjectIterator
import it.unimi.dsi.fastutil.objects.ObjectIterators
import it.unimi.dsi.fastutil.objects.ObjectList
import it.unimi.dsi.fastutil.objects.ObjectLists
import it.unimi.dsi.fastutil.objects.ObjectSet
import it.unimi.dsi.fastutil.objects.ObjectSets

internal val EmptyObjectCollection: ObjectCollection<Nothing> = ObjectSets.emptySet()

internal val EmptyObjectSet: ObjectSet<Nothing> = ObjectSets.emptySet()

internal val EmptyObjectList: ObjectList<Nothing> = ObjectLists.emptyList()

internal val EmptyObjectIterator: ObjectIterator<Nothing> = ObjectIterators.EMPTY_ITERATOR as ObjectIterator<Nothing>