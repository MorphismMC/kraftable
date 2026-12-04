package net.morphismmc.kraftable.concurrent

fun <T> threadLocal(initial: (() -> T)? = null) = ThreadLocalDelegate(initial)