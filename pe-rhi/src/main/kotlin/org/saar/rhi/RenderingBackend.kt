package org.saar.rhi

import org.saar.rhi.blending.BlendState
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.rasterization.RasterizationState
import org.saar.rhi.shader.RenderShaderProgram
import org.saar.rhi.shader.ShaderProgram

interface RenderingBackend {
    val api: RenderingApi

    fun compile(program: ShaderProgram): RenderShaderProgram

    fun renderState(state: BlendState): RenderState

    fun renderState(state: DepthStencilState): RenderState

    fun renderState(state: RasterizationState): RenderState
}
