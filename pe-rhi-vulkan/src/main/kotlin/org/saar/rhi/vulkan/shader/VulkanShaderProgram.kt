package org.saar.rhi.vulkan.shader

import org.lwjgl.vulkan.VkPipelineShaderStageCreateInfo
import org.saar.rhi.shader.CompiledShaderProgram

class VulkanShaderProgram internal constructor(
    private val stages: List<VulkanShaderStage>,
) : CompiledShaderProgram {

    fun pipelineStages(): VkPipelineShaderStageCreateInfo.Buffer {
        val stages = VkPipelineShaderStageCreateInfo.calloc(this.stages.size)
        for ((i, stage) in this.stages.withIndex()) {
            stage.writeTo(stages[i])
        }
        return stages
    }

    override fun delete() {
        this.stages.forEach(VulkanShaderStage::delete)
    }
}
