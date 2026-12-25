package org.saar.rhi.rasterization

import org.saar.rhi.RenderState
import org.saar.rhi.Rhi

fun RasterizationState.toRenderState(): RenderState = Rhi.backend.renderState(this)
