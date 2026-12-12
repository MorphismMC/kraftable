package net.morphismmc.kraftable.text

import org.apache.commons.lang3.builder.ReflectionToStringBuilder
import org.apache.commons.lang3.builder.ToStringBuilder

fun Any.buildToString(action: ToStringBuilder.() -> Unit): String
    = ToStringBuilder(this).apply(action).toString()

fun Any.buildToReflectionString(action: ReflectionToStringBuilder.() -> Unit): String
    = ReflectionToStringBuilder(this).apply(action).toString()
