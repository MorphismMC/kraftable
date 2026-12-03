@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

import it.unimi.dsi.fastutil.objects.ObjectIterator
import it.unimi.dsi.fastutil.objects.ObjectIterators
import it.unimi.dsi.fastutil.objects.ReferenceCollection
import it.unimi.dsi.fastutil.objects.ReferenceList
import it.unimi.dsi.fastutil.objects.ReferenceLists
import it.unimi.dsi.fastutil.objects.ReferenceSet
import it.unimi.dsi.fastutil.objects.ReferenceSets

internal val EmptyReferenceCollection: ReferenceCollection<Nothing> = ReferenceSets.emptySet()

internal val EmptyReferenceSet: ReferenceSet<Nothing> = ReferenceSets.emptySet()

internal val EmptyReferenceList: ReferenceList<Nothing> = ReferenceLists.emptyList()

internal val EmptyReferenceIterator: ObjectIterator<Nothing> = ObjectIterators.EMPTY_ITERATOR as ObjectIterator<Nothing>