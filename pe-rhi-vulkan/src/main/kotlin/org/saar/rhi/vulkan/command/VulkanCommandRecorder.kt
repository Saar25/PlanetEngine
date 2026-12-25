package org.saar.rhi.vulkan.command

import org.lwjgl.system.MemoryStack
import org.lwjgl.vulkan.VK10
import org.lwjgl.vulkan.VkCommandBuffer
import org.lwjgl.vulkan.VkRect2D
import org.lwjgl.vulkan.VkViewport
import org.saar.rhi.vulkan.pipeline.VulkanGraphicsPipeline

class VulkanCommandRecorder(
    private val commandBuffer: VkCommandBuffer,
) {
    fun setViewport(
        width: Int,
        height: Int,
        x: Float = 0f,
        y: Float = 0f,
        minDepth: Float = 0f,
        maxDepth: Float = 1f,
    ) {
        MemoryStack.stackPush().use { stack ->
            val viewport = VkViewport.calloc(1, stack)
            viewport[0].apply {
                x(x)
                y(y)
                width(width.toFloat())
                height(height.toFloat())
                minDepth(minDepth)
                maxDepth(maxDepth)
            }
            VK10.vkCmdSetViewport(this.commandBuffer, 0, viewport)
        }
    }

    fun setScissor(width: Int, height: Int, x: Int = 0, y: Int = 0) {
        MemoryStack.stackPush().use { stack ->
            val scissor = VkRect2D.calloc(1, stack)
            scissor[0].apply {
                offset().set(x, y)
                extent().set(width, height)
            }
            VK10.vkCmdSetScissor(this.commandBuffer, 0, scissor)
        }
    }

    fun bindPipeline(pipeline: VulkanGraphicsPipeline) {
        pipeline.bind(this.commandBuffer)
    }

    fun bindVertexBuffer(binding: Int, buffer: Long, offset: Long = 0L) {
        MemoryStack.stackPush().use { stack ->
            VK10.vkCmdBindVertexBuffers(
                this.commandBuffer,
                binding,
                stack.longs(buffer),
                stack.longs(offset),
            )
        }
    }

    fun draw(vertexCount: Int, instanceCount: Int = 1, firstVertex: Int = 0, firstInstance: Int = 0) {
        VK10.vkCmdDraw(this.commandBuffer, vertexCount, instanceCount, firstVertex, firstInstance)
    }
}
