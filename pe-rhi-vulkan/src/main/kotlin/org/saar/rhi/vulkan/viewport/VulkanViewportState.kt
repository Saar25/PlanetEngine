package org.saar.rhi.vulkan.viewport

import org.lwjgl.system.MemoryStack
import org.lwjgl.vulkan.VkPipelineViewportStateCreateInfo
import org.lwjgl.vulkan.VkRect2D
import org.lwjgl.vulkan.VkViewport
import org.saar.rhi.viewport.Scissor
import org.saar.rhi.viewport.Viewport
import org.saar.rhi.viewport.ViewportState

// TODO: should support dynamic viewport
fun ViewportState.toVulkan(): VkPipelineViewportStateCreateInfo {
    val viewports = createViewports(this.viewports)
    val scissors = createScissors(this.scissors)

    return VkPipelineViewportStateCreateInfo.calloc().apply {
        writeVulkan(this, viewports, scissors)
    }
}

internal fun ViewportState.writeVulkan(createInfo: VkPipelineViewportStateCreateInfo, stack: MemoryStack) {
    val viewports = createViewports(this.viewports, stack)
    val scissors = createScissors(this.scissors, stack)
    writeVulkan(createInfo, viewports, scissors)
}

private fun ViewportState.writeVulkan(
    createInfo: VkPipelineViewportStateCreateInfo,
    viewports: VkViewport.Buffer?,
    scissors: VkRect2D.Buffer?,
) {
    createInfo.`sType$Default`()
    viewports?.let {
        createInfo.viewportCount(it.capacity())
        createInfo.pViewports(it)
    }
    scissors?.let {
        createInfo.scissorCount(it.capacity())
        createInfo.pScissors(it)
    }
}

private fun createViewports(
    viewports: List<Viewport>,
    stack: MemoryStack? = null,
): VkViewport.Buffer? {
    if (viewports.isEmpty()) return null
    val buffer = if (stack == null) VkViewport.calloc(viewports.size) else VkViewport.calloc(viewports.size, stack)
    for ((i, viewport) in viewports.withIndex()) {
        val (x, y, width, height, minDepth, maxDepth) = viewport
        buffer[i].also {
            it.x(x).y(y)
            it.width(width).height(height)
            it.minDepth(minDepth ?: 0f).maxDepth(maxDepth ?: 1f)
        }
    }
    return buffer
}

private fun createScissors(
    scissors: List<Scissor>,
    stack: MemoryStack? = null,
): VkRect2D.Buffer? {
    if (scissors.isEmpty()) return null
    val buffer = if (stack == null) VkRect2D.calloc(scissors.size) else VkRect2D.calloc(scissors.size, stack)
    for ((i, scissor) in scissors.withIndex()) {
        val (x, y, width, height) = scissor
        buffer[i].also {
            it.offset().x(x).y(y)
            it.extent().width(width).height(height)
        }
    }
    return buffer
}
