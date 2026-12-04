package net.morphismmc.kraftable.math

import net.minecraft.util.math.Vec2f
import net.minecraft.util.math.Vec3d
import net.minecraft.util.math.Vec3i
import kotlin.math.acos
import kotlin.math.sqrt

// region int

operator fun Vec3i.plus(o: Vec3i): Vec3i = Vec3i(x + o.x, y + o.y, z + o.z)

operator fun Vec3i.plus(n: Int): Vec3i = Vec3i(x + n, y + n, z + n)

operator fun Vec3i.plus(n: Long): Vec3i = Vec3i((x + n).toDouble(), (y + n).toDouble(), (z + n).toDouble())

operator fun Vec3i.plus(n: Double): Vec3i = Vec3i(x + n, y + n, z + n)

operator fun Vec3i.plus(n: Float): Vec3i = Vec3i((x + n).toDouble(), (y + n).toDouble(), (z + n).toDouble())

operator fun Vec3i.minus(o: Vec3i): Vec3i = Vec3i(x - o.x, y - o.y, z - o.z)

operator fun Vec3i.minus(n: Int): Vec3i = Vec3i(x - n, y - n, z - n)

operator fun Vec3i.minus(n: Long): Vec3i = Vec3i((x - n).toDouble(), (y - n).toDouble(), (z - n).toDouble())

operator fun Vec3i.minus(n: Double): Vec3i = Vec3i(x - n, y - n, z - n)

operator fun Vec3i.minus(n: Float): Vec3i = Vec3i((x - n).toDouble(), (y - n).toDouble(), (z - n).toDouble())

operator fun Vec3i.times(o: Vec3d): Vec3i = Vec3i(x * o.x, y * o.y, z * o.z)

operator fun Vec3i.times(n: Int): Vec3i = Vec3i(x * n, y * n, z * n)

operator fun Vec3i.times(n: Long): Vec3i = Vec3i((x * n).toDouble(), (y * n).toDouble(), (z * n).toDouble())

operator fun Vec3i.times(n: Double): Vec3i = Vec3i(x * n, y * n, z * n)

operator fun Vec3i.times(n: Float): Vec3i = Vec3i((x * n).toDouble(), (y * n).toDouble(), (z * n).toDouble())

operator fun Vec3i.div(o: Vec3d): Vec3i = Vec3i(x / o.x, y / o.y, z / o.z)

operator fun Vec3i.div(n: Int): Vec3i = Vec3i(x / n, y / n, z / n)

operator fun Vec3i.div(n: Long): Vec3i = Vec3i((x / n).toDouble(), (y / n).toDouble(), (z / n).toDouble())

operator fun Vec3i.div(n: Double): Vec3i = Vec3i(x / n, y / n, z / n)

operator fun Vec3i.div(n: Float): Vec3i = Vec3i((x / n).toDouble(), (y / n).toDouble(), (z / n).toDouble())

val Vec3i.lengthSquared: Int
    get() = x * x + y * y + z * z

val Vec3i.length: Int
    get() = sqrt(lengthSquared.toDouble()).toInt()

infix fun Vec3i.dot(o: Vec3i): Int = x * o.x + y * o.y + z * o.z

infix fun Vec3i.cross(o: Vec3i): Vec3i = crossProduct(o)

infix fun Vec3i.angle(o: Vec3i): Int = acos(((this dot o) / (length * o.length)).toDouble()).toInt()

// endregion

// region double

operator fun Vec3d.plus(o: Vec3d): Vec3d = Vec3d(x + o.x, y + o.y, z + o.z)

operator fun Vec3d.plus(n: Int): Vec3d = Vec3d(x + n, y + n, z + n)

operator fun Vec3d.plus(n: Long): Vec3d = Vec3d(x + n, y + n, z + n)

operator fun Vec3d.plus(n: Double): Vec3d = Vec3d(x + n, y + n, z + n)

operator fun Vec3d.plus(n: Float): Vec3d = Vec3d(x + n, y + n, z + n)

operator fun Vec3d.minus(o: Vec3d): Vec3d = Vec3d(x - o.x, y - o.y, z - o.z)

operator fun Vec3d.minus(n: Int): Vec3d = Vec3d(x - n, y - n, z - n)

operator fun Vec3d.minus(n: Long): Vec3d = Vec3d(x - n, y - n, z - n)

operator fun Vec3d.minus(n: Double): Vec3d = Vec3d(x - n, y - n, z - n)

operator fun Vec3d.minus(n: Float): Vec3d = Vec3d(x - n, y - n, z - n)

operator fun Vec3d.times(o: Vec3d): Vec3d = Vec3d(x * o.x, y * o.y, z * o.z)

operator fun Vec3d.times(n: Int): Vec3d = Vec3d(x * n, y * n, z * n)

operator fun Vec3d.times(n: Long): Vec3d = Vec3d(x * n, y * n, z * n)

operator fun Vec3d.times(n: Double): Vec3d = Vec3d(x * n, y * n, z * n)

operator fun Vec3d.times(n: Float): Vec3d = Vec3d(x * n, y * n, z * n)

operator fun Vec3d.div(o: Vec3d): Vec3d = Vec3d(x / o.x, y / o.y, z / o.z)

operator fun Vec3d.div(n: Int): Vec3d = Vec3d(x / n, y / n, z / n)

operator fun Vec3d.div(n: Long): Vec3d = Vec3d(x / n, y / n, z / n)

operator fun Vec3d.div(n: Double): Vec3d = Vec3d(x / n, y / n, z / n)

operator fun Vec3d.div(n: Float): Vec3d = Vec3d(x / n, y / n, z / n)

val Vec3d.lengthSquared: Double
    get() = x * x + y * y + z * z

val Vec3d.length: Double
    get() = sqrt(lengthSquared)

infix fun Vec3d.dot(o: Vec3d): Double = x * o.x + y * o.y + z * o.z

infix fun Vec3d.cross(o: Vec3d): Vec3d = crossProduct(o)

infix fun Vec3d.angle(o: Vec3d): Double = acos((this dot o) / (length * o.length))

// endregion

// region float

operator fun Vec2f.plus(o: Vec2f): Vec2f = Vec2f(x + o.x, y + o.y)

operator fun Vec2f.plus(n: Int): Vec2f = Vec2f(x + n, y + n)

operator fun Vec2f.plus(n: Long): Vec2f = Vec2f(x + n, y + n)

operator fun Vec2f.plus(n: Double): Vec2f = Vec2f((x + n).toFloat(), (y + n).toFloat())

operator fun Vec2f.plus(n: Float): Vec2f = Vec2f(x + n, y + n)

operator fun Vec2f.minus(o: Vec2f): Vec2f = Vec2f(x - o.x, y - o.y)

operator fun Vec2f.minus(n: Int): Vec2f = Vec2f(x - n, y - n)

operator fun Vec2f.minus(n: Long): Vec2f = Vec2f(x - n, y - n)

operator fun Vec2f.minus(n: Double): Vec2f = Vec2f((x - n).toFloat(), (y - n).toFloat())

operator fun Vec2f.minus(n: Float): Vec2f = Vec2f(x - n, y - n)

operator fun Vec2f.times(o: Vec2f): Vec2f = Vec2f(x * o.x, y * o.y)

operator fun Vec2f.times(n: Int): Vec2f = Vec2f(x * n, y * n)

operator fun Vec2f.times(n: Long): Vec2f = Vec2f(x * n, y * n)

operator fun Vec2f.times(n: Double): Vec2f = Vec2f((x * n).toFloat(), (y * n).toFloat())

operator fun Vec2f.times(n: Float): Vec2f = Vec2f(x * n, y * n)

operator fun Vec2f.div(o: Vec2f): Vec2f = Vec2f(x / o.x, y / o.y)

operator fun Vec2f.div(n: Int): Vec2f = Vec2f(x / n, y / n)

operator fun Vec2f.div(n: Long): Vec2f = Vec2f(x / n, y / n)

operator fun Vec2f.div(n: Double): Vec2f = Vec2f((x / n).toFloat(), (y / n).toFloat())

operator fun Vec2f.div(n: Float): Vec2f = Vec2f(x / n, y / n)

// endregion