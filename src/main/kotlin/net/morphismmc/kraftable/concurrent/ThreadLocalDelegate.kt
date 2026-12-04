package net.morphismmc.kraftable.concurrent

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class ThreadLocalDelegate<T>(delegate: (() -> T)?) : ReadWriteProperty<Any, T> {

    private val thread = delegate?.let { ThreadLocal.withInitial(delegate) } ?: ThreadLocal()

    override operator fun getValue(thisRef: Any, property: KProperty<*>): T = thread.get()

    override operator fun setValue(thisRef: Any, property: KProperty<*>, value: T) = thread.set(value)
}