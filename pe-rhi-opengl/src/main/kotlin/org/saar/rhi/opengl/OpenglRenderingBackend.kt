package org.saar.rhi.opengl

import org.saar.rhi.RenderState
import org.saar.rhi.RenderingApi
import org.saar.rhi.RenderingBackend
import org.saar.rhi.blending.BlendState
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.opengl.blending.OpenglBlendState
import org.saar.rhi.opengl.depthstencil.OpenglDepthStencilState
import org.saar.rhi.opengl.rasterization.OpenglRasterizationState
import org.saar.rhi.opengl.shader.OpenglShaderCompiler
import org.saar.rhi.rasterization.RasterizationState
import org.saar.rhi.shader.RenderShaderProgram
import org.saar.rhi.shader.ShaderProgram

class OpenglRenderingBackend : RenderingBackend {
    override val api: RenderingApi = RenderingApi.OPENGL

    override fun compile(program: ShaderProgram): RenderShaderProgram =
        OpenglShaderCompiler.compile(program)

    override fun renderState(state: BlendState): RenderState = OpenglBlendState(state)

    override fun renderState(state: DepthStencilState): RenderState = OpenglDepthStencilState(state)

    override fun renderState(state: RasterizationState): RenderState = OpenglRasterizationState(state)
}
