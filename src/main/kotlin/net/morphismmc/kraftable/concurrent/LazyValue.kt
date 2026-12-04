package net.morphismmc.kraftable.concurrent

class LazyValue<T>(private val delegate: () -> T) {

    @Volatile
    private var cachedValue: T? = null

    fun invalidate() {
        cachedValue = null
    }

    fun get() = cachedValue ?: synchronized(this) {
        cachedValue ?: delegate().also { cachedValue = it }
    }
}