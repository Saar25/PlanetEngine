package org.saar.rhi.vulkan.shader

import org.lwjgl.vulkan.VkPipelineShaderStageCreateInfo
import org.saar.rhi.shader.RenderShaderProgram

class VulkanShaderProgram internal constructor(
    private val stages: List<VulkanShaderStage>,
) : RenderShaderProgram {

    fun pipelineStages(): VkPipelineShaderStageCreateInfo.Buffer {
        val stages = VkPipelineShaderStageCreateInfo.calloc(this.stages.size)
        for ((i, stage) in this.stages.withIndex()) {
            stage.writeTo(stages[i])
        }
        return stages
    }

    override fun bind() = unsupported("binding a shader program")

    override fun getUniformLocation(name: String): Int = unsupported("uniform location lookup")

    override fun bindAttribute(location: Int, name: String) =
        unsupported("vertex attribute binding")

    override fun bindFragmentOutput(location: Int, name: String) =
        unsupported("fragment output binding")

    override fun delete() {
        this.stages.forEach(VulkanShaderStage::delete)
    }

    private fun unsupported(operation: String): Nothing = throw UnsupportedOperationException(
        "Vulkan does not support $operation; " +
            "configure shaders through VulkanGraphicsPipelineBuilder instead",
    )
}
