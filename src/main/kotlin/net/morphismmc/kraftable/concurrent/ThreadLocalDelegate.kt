package net.morphismmc.kraftable.concurrent

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class ThreadLocalDelegate<T>(initial: (() -> T)?) : ReadWriteProperty<Any, T> {

    private val thread = initial?.let { ThreadLocal.withInitial(initial) } ?: ThreadLocal()

    override operator fun getValue(thisRef: Any, property: KProperty<*>): T = thread.get()

    override operator fun setValue(thisRef: Any, property: KProperty<*>, value: T) = thread.set(value)
}