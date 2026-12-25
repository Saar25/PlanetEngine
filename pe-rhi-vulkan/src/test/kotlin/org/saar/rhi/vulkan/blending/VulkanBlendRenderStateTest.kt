package org.saar.rhi.vulkan.blending

import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.test.assertSame
import org.saar.rhi.blending.BlendState

class VulkanBlendRenderStateTest {

    @Test
    fun `retains the Vulkan blend state`() {
        val givenState = givenBlendState()

        val actual = VulkanBlendRenderState(givenState).state

        assertSame(givenState, actual)
    }

    @Test
    fun `apply is unsupported for Vulkan blend render states`() {
        val givenRenderState = VulkanBlendRenderState(givenBlendState())

        assertFailsWith<UnsupportedOperationException> {
            givenRenderState.apply()
        }
    }

    private fun givenBlendState(): BlendState = BlendState()
}
