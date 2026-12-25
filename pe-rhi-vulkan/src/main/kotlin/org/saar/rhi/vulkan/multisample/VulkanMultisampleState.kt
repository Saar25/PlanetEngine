package org.saar.rhi.vulkan.multisample

import org.lwjgl.vulkan.VkPipelineMultisampleStateCreateInfo
import org.saar.rhi.multisample.MultisampleState

fun MultisampleState.toVulkan(): VkPipelineMultisampleStateCreateInfo =
    VkPipelineMultisampleStateCreateInfo.calloc().apply {
        writeVulkan(this)
    }

internal fun MultisampleState.writeVulkan(createInfo: VkPipelineMultisampleStateCreateInfo) {
    createInfo.`sType$Default`()
    this.rasterizationSamplesBits?.let {
        createInfo.rasterizationSamples(if (it == 0) 0 else 1 shl (it - 1))
    }
    this.sampleShadingEnable?.let { createInfo.sampleShadingEnable(it) }
    this.minSampleShading?.let { createInfo.minSampleShading(it) }
    // this.sampleMask?.let { createInfo.pSampleMask(createInfo.sampleMask(intArrayOf(it))) }
    this.alphaToCoverageEnable?.let { createInfo.alphaToCoverageEnable(it) }
    this.alphaToOneEnable?.let { createInfo.alphaToOneEnable(it) }
}
