package org.saar.rhi.vulkan.shader

import org.lwjgl.BufferUtils
import org.lwjgl.system.MemoryStack
import org.lwjgl.vulkan.VkAllocationCallbacks
import org.lwjgl.vulkan.VkDevice
import org.saar.rhi.shader.ShaderCompiler
import org.saar.rhi.shader.ShaderProgram
import org.saar.rhi.shader.ShaderStage
import org.saar.rhi.vulkan.shaderc.ShadercCompileOptions
import org.saar.rhi.vulkan.shaderc.ShadercCompiler
import org.saar.rhi.vulkan.shaderc.ShadercEnvVersion
import org.saar.rhi.vulkan.shaderc.ShadercOptimizationLevel
import org.saar.rhi.vulkan.shaderc.ShadercSpirvVersion
import org.saar.rhi.vulkan.shaderc.ShadercTargetEnv
import java.nio.ByteBuffer

class VulkanShaderCompiler(
    private val device: VkDevice,
    private val allocator: VkAllocationCallbacks? = null,
) : ShaderCompiler<VulkanShaderProgram> {

    override fun compile(program: ShaderProgram): VulkanShaderProgram {
        val stages = mutableListOf<VulkanShaderStage>()
        try {
            program.stages.forEach { stage ->
                stages += VulkanShaderStage(
                    module = createVulkanShaderModule(this.device, this.allocator, stage.compile()),
                    type = stage.type,
                    entryPoint = stage.entryPoint,
                )
            }
        } catch (e: Throwable) {
            stages.forEach(VulkanShaderStage::delete)
            throw e
        }
        return VulkanShaderProgram(stages)
    }

    private fun ShaderStage.compile(): ByteBuffer {
        val source = ByteBuffer.wrap(this.source.code.toByteArray(Charsets.UTF_8))

        val result = ShadercCompileOptions.create().use { options ->
            options
                .setTargetEnv(ShadercTargetEnv.VULKAN, ShadercEnvVersion.VULKAN_1_2)
                .setTargetSpirv(ShadercSpirvVersion.V1_4)
                .setOptimizationLevel(ShadercOptimizationLevel.PERFORMANCE)

            ShadercCompiler.create().use { compiler ->
                MemoryStack.stackPush().use { stack ->
                    compiler.compileOrThrow(
                        source,
                        this.type,
                        stack.UTF8(this.source.name),
                        stack.UTF8(this.entryPoint ?: "main"),
                        options,
                    )
                }
            }
        }

        return result.use { compilation ->
            BufferUtils.createByteBuffer(compilation.length.toInt())
                .put(compilation.bytes)
                .flip()
        }
    }
}
