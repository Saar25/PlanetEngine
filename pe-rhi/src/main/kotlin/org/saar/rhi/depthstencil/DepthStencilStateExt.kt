package org.saar.rhi.depthstencil

import org.saar.rhi.RenderState
import org.saar.rhi.Rhi

fun DepthStencilState.toRenderState(): RenderState = Rhi.backend.renderState(this)
