package org.saar.rhi.vulkan.shader

import org.lwjgl.system.MemoryUtil
import org.lwjgl.vulkan.VK10
import org.lwjgl.vulkan.VkAllocationCallbacks
import org.lwjgl.vulkan.VkDevice
import org.lwjgl.vulkan.VkShaderModuleCreateInfo
import org.saar.rhi.vulkan.result.translateVulkanResult
import java.nio.ByteBuffer

class VulkanShaderModule internal constructor(
    private val device: VkDevice,
    private val allocator: VkAllocationCallbacks?,
    val handle: Long,
) {
    fun delete() {
        VK10.vkDestroyShaderModule(this.device, this.handle, this.allocator)
    }
}

internal fun createVulkanShaderModule(
    device: VkDevice,
    allocator: VkAllocationCallbacks?,
    code: ByteBuffer,
): VulkanShaderModule {
    val createInfo = VkShaderModuleCreateInfo.calloc().apply {
        `sType$Default`()
        pCode(code)
    }
    val pShaderModule = MemoryUtil.memAllocLong(1)

    return try {
        val err = VK10.vkCreateShaderModule(device, createInfo, allocator, pShaderModule)
        if (err != VK10.VK_SUCCESS) {
            throw AssertionError("Failed to create shader module: " + translateVulkanResult(err))
        }
        VulkanShaderModule(device, allocator, pShaderModule.get(0))
    } finally {
        MemoryUtil.memFree(pShaderModule)
        createInfo.free()
    }
}
