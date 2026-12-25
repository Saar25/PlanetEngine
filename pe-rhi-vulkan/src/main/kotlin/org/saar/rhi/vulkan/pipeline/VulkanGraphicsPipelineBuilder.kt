package org.saar.rhi.vulkan.pipeline

import org.lwjgl.system.MemoryStack
import org.lwjgl.vulkan.*
import org.saar.rhi.blending.BlendState
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.inputassembly.InputAssemblyState
import org.saar.rhi.multisample.MultisampleState
import org.saar.rhi.rasterization.RasterizationState
import org.saar.rhi.viewport.ViewportState
import org.saar.rhi.vulkan.blending.writeVulkan
import org.saar.rhi.vulkan.depthstencil.writeVulkan
import org.saar.rhi.vulkan.inputassembly.writeVulkan
import org.saar.rhi.vulkan.multisample.writeVulkan
import org.saar.rhi.vulkan.rasterization.writeVulkan
import org.saar.rhi.vulkan.result.translateVulkanResult
import org.saar.rhi.vulkan.shader.VulkanShaderProgram
import org.saar.rhi.vulkan.viewport.writeVulkan

class VulkanGraphicsPipelineBuilder(
    private val device: VkDevice,
    private val renderPass: Long,
    private val pipelineLayout: Long,
    private val shaderProgram: VulkanShaderProgram,
    private val allocator: VkAllocationCallbacks? = null,
) {
    private var vertexInputState: VkPipelineVertexInputStateCreateInfo? = null
    private var inputAssemblyState = InputAssemblyState()
    private var rasterizationState = RasterizationState()
    private var blendState = BlendState()
    private var depthStencilState: DepthStencilState? = null
    private var multisampleState = MultisampleState()
    private var viewportState = ViewportState()
    private var dynamicStates = IntArray(0)

    fun vertexInput(state: VkPipelineVertexInputStateCreateInfo) = apply {
        this.vertexInputState = state
    }

    fun inputAssembly(state: InputAssemblyState) = apply {
        this.inputAssemblyState = state
    }

    fun rasterization(state: RasterizationState) = apply {
        this.rasterizationState = state
    }

    fun blend(state: BlendState) = apply {
        this.blendState = state
    }

    fun depthStencil(state: DepthStencilState?) = apply {
        this.depthStencilState = state
    }

    fun multisample(state: MultisampleState) = apply {
        this.multisampleState = state
    }

    fun viewport(state: ViewportState) = apply {
        this.viewportState = state
    }

    fun dynamicStates(vararg states: Int) = apply {
        this.dynamicStates = states.copyOf()
    }

    fun build(): VulkanGraphicsPipeline {
        val shaderStages = this.shaderProgram.pipelineStages()
        try {
            return MemoryStack.stackPush().use { stack ->
                val vertexInputState = this.vertexInputState
                    ?: VkPipelineVertexInputStateCreateInfo.calloc(stack).apply { `sType$Default`() }

                val inputAssemblyState = VkPipelineInputAssemblyStateCreateInfo.calloc(stack)
                this.inputAssemblyState.writeVulkan(inputAssemblyState)

                val rasterizationState = VkPipelineRasterizationStateCreateInfo.calloc(stack)
                this.rasterizationState.writeVulkan(rasterizationState)

                val colorBlendState = VkPipelineColorBlendStateCreateInfo.calloc(stack)
                this.blendState.writeVulkan(colorBlendState, stack)

                val depthStencilState = this.depthStencilState?.let { state ->
                    VkPipelineDepthStencilStateCreateInfo.calloc(stack).also { state.writeVulkan(it) }
                }

                val multisampleState = VkPipelineMultisampleStateCreateInfo.calloc(stack)
                this.multisampleState.writeVulkan(multisampleState)

                val viewportState = VkPipelineViewportStateCreateInfo.calloc(stack)
                this.viewportState.writeVulkan(viewportState, stack)

                val dynamicState = if (this.dynamicStates.isEmpty()) {
                    null
                } else {
                    VkPipelineDynamicStateCreateInfo.calloc(stack).apply {
                        `sType$Default`()
                        pDynamicStates(stack.ints(*this@VulkanGraphicsPipelineBuilder.dynamicStates))
                    }
                }

                val pipelineCreateInfo = VkGraphicsPipelineCreateInfo.calloc(1, stack)
                pipelineCreateInfo.`sType$Default`()
                pipelineCreateInfo.layout(this.pipelineLayout)
                pipelineCreateInfo.renderPass(this.renderPass)
                pipelineCreateInfo.pVertexInputState(vertexInputState)
                pipelineCreateInfo.pInputAssemblyState(inputAssemblyState)
                pipelineCreateInfo.pRasterizationState(rasterizationState)
                pipelineCreateInfo.pColorBlendState(colorBlendState)
                pipelineCreateInfo.pMultisampleState(multisampleState)
                pipelineCreateInfo.pViewportState(viewportState)
                pipelineCreateInfo.pDepthStencilState(depthStencilState)
                pipelineCreateInfo.pStages(shaderStages)
                pipelineCreateInfo.pDynamicState(dynamicState)

                val pPipelines = stack.mallocLong(1)
                val err = VK10.vkCreateGraphicsPipelines(
                    this.device,
                    VK10.VK_NULL_HANDLE,
                    pipelineCreateInfo,
                    this.allocator,
                    pPipelines,
                )
                if (err != VK10.VK_SUCCESS) {
                    throw AssertionError("Failed to create pipeline: ${translateVulkanResult(err)}")
                }
                VulkanGraphicsPipeline(this.device, this.allocator, pPipelines[0])
            }
        } finally {
            shaderStages.free()
        }
    }
}
