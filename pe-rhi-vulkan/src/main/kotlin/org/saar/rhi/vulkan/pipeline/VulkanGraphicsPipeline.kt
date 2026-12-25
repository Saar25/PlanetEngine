package org.saar.rhi.vulkan.pipeline

import org.lwjgl.vulkan.VK10
import org.lwjgl.vulkan.VkAllocationCallbacks
import org.lwjgl.vulkan.VkCommandBuffer
import org.lwjgl.vulkan.VkDevice

class VulkanGraphicsPipeline internal constructor(
    private val device: VkDevice,
    private val allocator: VkAllocationCallbacks?,
    val handle: Long,
) {
    fun bind(commandBuffer: VkCommandBuffer) {
        VK10.vkCmdBindPipeline(commandBuffer, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, this.handle)
    }

    fun delete() {
        VK10.vkDestroyPipeline(this.device, this.handle, this.allocator)
    }
}
