@file:Suppress("UNCHECKED_CAST")
package net.morphismmc.kraftable.collection

inline fun <reified T> Array<T>.add(element: T): Array<T>
{
    val arr = copyOf(size + 1)
    arr[size] = element
    return arr as Array<T>
}