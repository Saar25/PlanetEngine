package org.saar.core.renderer.state

import org.saar.rhi.RenderState
import org.saar.rhi.blending.BlendState
import org.saar.rhi.blending.toRenderState
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.depthstencil.toRenderState
import org.saar.rhi.rasterization.RasterizationState
import org.saar.rhi.rasterization.toRenderState

object DefaultRenderState : RenderState {

    val rasterizationRenderState = RasterizationState().toRenderState()
    val depthStencilRenderState = DepthStencilState().toRenderState()
    val blendRenderState = BlendState().toRenderState()

    override fun apply() {
        this.rasterizationRenderState.apply()
        this.depthStencilRenderState.apply()
        this.blendRenderState.apply()
    }
}