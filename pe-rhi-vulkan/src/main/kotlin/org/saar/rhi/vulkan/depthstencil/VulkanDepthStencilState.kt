package org.saar.rhi.vulkan.depthstencil

import org.lwjgl.vulkan.VK10
import org.lwjgl.vulkan.VkPipelineDepthStencilStateCreateInfo
import org.lwjgl.vulkan.VkStencilOpState
import org.saar.rhi.RenderState
import org.saar.rhi.depthstencil.CompareOp
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.depthstencil.StencilOp
import org.saar.rhi.depthstencil.StencilOpState

fun DepthStencilState.toVulkan(): VkPipelineDepthStencilStateCreateInfo =
    VkPipelineDepthStencilStateCreateInfo.calloc().apply {
        writeVulkan(this)
    }

internal fun DepthStencilState.writeVulkan(createInfo: VkPipelineDepthStencilStateCreateInfo) {
    createInfo.`sType$Default`()

    this.depthTestEnable?.let { createInfo.depthTestEnable(it) }
    this.depthWriteEnable?.let { createInfo.depthWriteEnable(it) }
    this.depthCompareOp?.let { createInfo.depthCompareOp(it.vkValue) }
    this.depthBoundsTestEnable?.let { createInfo.depthBoundsTestEnable(it) }
    this.stencilTestEnable?.let { createInfo.stencilTestEnable(it) }

    this.front?.let { createInfo.front().fillStencilOpState(it) }
    this.back?.let { createInfo.back().fillStencilOpState(it) }

    this.minDepthBounds?.let { createInfo.minDepthBounds(it) }
    this.maxDepthBounds?.let { createInfo.maxDepthBounds(it) }
}

class VulkanDepthStencilRenderState(val state: DepthStencilState) : RenderState {
    override fun apply() {
        throw UnsupportedOperationException(
            "Vulkan depth/stencil state is fixed when the graphics pipeline is created; " +
                "configure it through VulkanGraphicsPipelineBuilder",
        )
    }
}

private fun VkStencilOpState.fillStencilOpState(src: StencilOpState) {
    src.failOp?.let { failOp(it.vkValue) }
    src.passOp?.let { passOp(it.vkValue) }
    src.depthFailOp?.let { depthFailOp(it.vkValue) }
    src.compareOp?.let { compareOp(it.vkValue) }
    src.compareMask?.let { compareMask(it) }
    src.writeMask?.let { writeMask(it) }
    src.reference?.let { reference(it) }
}

private val CompareOp.vkValue
    get() = when (this) {
        CompareOp.NEVER -> VK10.VK_COMPARE_OP_NEVER
        CompareOp.LESS -> VK10.VK_COMPARE_OP_LESS
        CompareOp.EQUAL -> VK10.VK_COMPARE_OP_EQUAL
        CompareOp.LESS_OR_EQUAL -> VK10.VK_COMPARE_OP_LESS_OR_EQUAL
        CompareOp.GREATER -> VK10.VK_COMPARE_OP_GREATER
        CompareOp.NOT_EQUAL -> VK10.VK_COMPARE_OP_NOT_EQUAL
        CompareOp.GREATER_OR_EQUAL -> VK10.VK_COMPARE_OP_GREATER_OR_EQUAL
        CompareOp.ALWAYS -> VK10.VK_COMPARE_OP_ALWAYS
    }

private val StencilOp.vkValue
    get() = when (this) {
        StencilOp.KEEP -> VK10.VK_STENCIL_OP_KEEP
        StencilOp.ZERO -> VK10.VK_STENCIL_OP_ZERO
        StencilOp.REPLACE -> VK10.VK_STENCIL_OP_REPLACE
        StencilOp.INCREMENT_AND_CLAMP -> VK10.VK_STENCIL_OP_INCREMENT_AND_CLAMP
        StencilOp.DECREMENT_AND_CLAMP -> VK10.VK_STENCIL_OP_DECREMENT_AND_CLAMP
        StencilOp.INVERT -> VK10.VK_STENCIL_OP_INVERT
        StencilOp.INCREMENT_AND_WRAP -> VK10.VK_STENCIL_OP_INCREMENT_AND_WRAP
        StencilOp.DECREMENT_AND_WRAP -> VK10.VK_STENCIL_OP_DECREMENT_AND_WRAP
    }
