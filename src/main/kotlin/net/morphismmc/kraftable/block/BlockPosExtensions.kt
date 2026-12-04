package net.morphismmc.kraftable.block

import net.minecraft.util.EnumFacing
import net.minecraft.util.math.BlockPos
import net.minecraft.util.math.Vec3d
import net.minecraft.util.math.Vec3i

operator fun BlockPos.plus(o: BlockPos): BlockPos = BlockPos(x + o.x, y + o.y, z + o.z)

operator fun BlockPos.plus(o: Vec3i): BlockPos = BlockPos(x + o.x, y + o.y, z + o.z)

operator fun BlockPos.plus(o: Vec3d): BlockPos = BlockPos(x + o.x, y + o.y, z + o.z)

operator fun BlockPos.minus(o: BlockPos): BlockPos = BlockPos(x - o.x, y - o.y, z - o.z)

operator fun BlockPos.minus(o: Vec3i): BlockPos = BlockPos(x - o.x, y - o.y, z - o.z)

operator fun BlockPos.minus(o: Vec3d): BlockPos = BlockPos(x - o.x, y - o.y, z - o.z)

operator fun BlockPos.times(o: BlockPos): BlockPos = BlockPos(x * o.x, y * o.y, z * o.z)

operator fun BlockPos.times(o: Vec3i): BlockPos = BlockPos(x * o.x, y * o.y, z * o.z)

operator fun BlockPos.times(o: Vec3d): BlockPos = BlockPos(x * o.x, y * o.y, z * o.z)

operator fun BlockPos.div(o: BlockPos): BlockPos = BlockPos(x / o.x, y / o.y, z / o.z)

operator fun BlockPos.div(o: Vec3i): BlockPos = BlockPos(x / o.x, y / o.y, z / o.z)

operator fun BlockPos.div(o: Vec3d): BlockPos = BlockPos(x / o.x, y / o.y, z / o.z)

fun BlockPos.copy(): BlockPos.MutableBlockPos
    = BlockPos.MutableBlockPos(this)

fun BlockPos.horizontal(index: Int): BlockPos
    = offset(EnumFacing.byHorizontalIndex(index))

fun BlockPos.horizontalYRotate(index: Int): BlockPos
    = offset(EnumFacing.byHorizontalIndex(index).rotateY())

fun BlockPos.MutableBlockPos.moveUp(n: Int = 1): BlockPos.MutableBlockPos
    = move(EnumFacing.UP, n)

fun BlockPos.MutableBlockPos.moveHorizontal(index: Int): BlockPos.MutableBlockPos
    = move(EnumFacing.byHorizontalIndex(index))

fun BlockPos.MutableBlockPos.moveHorizontalRotateY(index: Int): BlockPos.MutableBlockPos
    = move(EnumFacing.byHorizontalIndex(index).rotateY())

fun BlockPos.MutableBlockPos.moveHorizontalRotateYCCW(index: Int): BlockPos.MutableBlockPos
    = move(EnumFacing.byHorizontalIndex(index).rotateYCCW())