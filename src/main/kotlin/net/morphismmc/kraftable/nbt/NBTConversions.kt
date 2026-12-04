package net.morphismmc.kraftable.nbt

import net.minecraft.nbt.CompressedStreamTools
import net.minecraft.nbt.NBTTagCompound
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream

fun NBTTagCompound.toByteArray(): ByteArray {
    val buffer = ByteArrayOutputStream()
    DataOutputStream(buffer).use {
        CompressedStreamTools.write(this, it)
    }
    return buffer.toByteArray()
}

fun ByteArray.toNBTTagCompound(): NBTTagCompound = DataInputStream(ByteArrayInputStream(this)).use {
    CompressedStreamTools.read(it)
}