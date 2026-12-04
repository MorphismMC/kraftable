package net.morphismmc.kraftable.concurrent

fun <T> threadLocal(delegate: (() -> T)? = null) = ThreadLocalDelegate(delegate)

fun <T> lazyValue(delegate: () -> T) = LazyValue(delegate)