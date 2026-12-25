package org.saar.core.renderer.forward

import org.saar.core.camera.ICamera
import org.saar.core.renderer.RenderContext
import org.saar.core.renderer.RenderPass
import org.saar.core.renderer.state.CompositeRenderState
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.depthstencil.StencilOpState
import org.saar.rhi.depthstencil.toRenderState
import org.saar.rhi.rasterization.CullMode
import org.saar.rhi.rasterization.FrontFace
import org.saar.rhi.rasterization.RasterizationState
import org.saar.rhi.rasterization.toRenderState

class ForwardNodeRenderPass(
    private val camera: ICamera,
    private val renderNode: ForwardRenderNode
) : RenderPass {

    override val renderState = CompositeRenderState(
        DepthStencilState(stencil = StencilOpState.ALWAYS_WRITE).toRenderState(),
        RasterizationState(
            cullMode = CullMode.BACK,
            frontFace = FrontFace.COUNTER_CLOCKWISE,
        ).toRenderState(),
    )

    override fun render(context: RenderContext) {
        val forwardContext = ForwardRenderContext(context, this.camera)
        this.renderNode.renderForward(forwardContext)
    }

    override fun delete() = this.renderNode.delete()
}

fun ForwardRenderNode.asForwardRenderPass(camera: ICamera) = ForwardNodeRenderPass(camera, this)