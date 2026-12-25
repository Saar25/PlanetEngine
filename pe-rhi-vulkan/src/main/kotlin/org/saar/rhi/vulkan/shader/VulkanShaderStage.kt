package org.saar.rhi.vulkan.shader

import org.lwjgl.system.MemoryUtil
import org.lwjgl.vulkan.VK10
import org.lwjgl.vulkan.VkPipelineShaderStageCreateInfo
import org.saar.rhi.shader.ShaderStageType

class VulkanShaderStage internal constructor(
    internal val module: VulkanShaderModule,
    val type: ShaderStageType,
    entryPoint: String?,
) {
    private val entryPointName = MemoryUtil.memASCII(entryPoint ?: "main")

    internal fun writeTo(createInfo: VkPipelineShaderStageCreateInfo) {
        createInfo.`sType$Default`()
        createInfo.stage(this.type.vkValue)
        createInfo.pName(this.entryPointName)
        createInfo.module(this.module.handle)
    }

    internal fun delete() {
        this.module.delete()
        MemoryUtil.memFree(this.entryPointName)
    }
}

val ShaderStageType.vkValue
    get() = when (this) {
        ShaderStageType.VERTEX -> VK10.VK_SHADER_STAGE_VERTEX_BIT
        ShaderStageType.TESSELLATION_CONTROL -> VK10.VK_SHADER_STAGE_TESSELLATION_CONTROL_BIT
        ShaderStageType.TESSELLATION_EVALUATION -> VK10.VK_SHADER_STAGE_TESSELLATION_EVALUATION_BIT
        ShaderStageType.GEOMETRY -> VK10.VK_SHADER_STAGE_GEOMETRY_BIT
        ShaderStageType.FRAGMENT -> VK10.VK_SHADER_STAGE_FRAGMENT_BIT
        ShaderStageType.COMPUTE -> VK10.VK_SHADER_STAGE_COMPUTE_BIT
    }
