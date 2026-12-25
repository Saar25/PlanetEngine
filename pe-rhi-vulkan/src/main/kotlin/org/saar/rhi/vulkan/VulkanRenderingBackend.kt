package org.saar.rhi.vulkan

import org.lwjgl.vulkan.VkAllocationCallbacks
import org.lwjgl.vulkan.VkDevice
import org.saar.rhi.RenderState
import org.saar.rhi.RenderingApi
import org.saar.rhi.RenderingBackend
import org.saar.rhi.blending.BlendState
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.rasterization.RasterizationState
import org.saar.rhi.shader.ShaderProgram
import org.saar.rhi.vulkan.blending.VulkanBlendRenderState
import org.saar.rhi.vulkan.depthstencil.VulkanDepthStencilRenderState
import org.saar.rhi.vulkan.rasterization.VulkanRasterizationRenderState
import org.saar.rhi.vulkan.shader.VulkanShaderCompiler
import org.saar.rhi.vulkan.shader.VulkanShaderProgram

class VulkanRenderingBackend(
    device: VkDevice,
    allocator: VkAllocationCallbacks? = null,
) : RenderingBackend {
    override val api: RenderingApi = RenderingApi.VULKAN

    private val compiler = VulkanShaderCompiler(device, allocator)

    override fun compile(program: ShaderProgram): VulkanShaderProgram = this.compiler.compile(program)

    override fun renderState(state: BlendState): RenderState = VulkanBlendRenderState(state)

    override fun renderState(state: DepthStencilState): RenderState = VulkanDepthStencilRenderState(state)

    override fun renderState(state: RasterizationState): RenderState = VulkanRasterizationRenderState(state)
}
