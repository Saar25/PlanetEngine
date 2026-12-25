package org.saar.rhi.blending

import org.saar.rhi.RenderState
import org.saar.rhi.Rhi

fun BlendState.toRenderState(): RenderState = Rhi.backend.renderState(this)
