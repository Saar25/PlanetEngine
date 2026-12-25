package org.saar.rhi.vulkan.shader

import kotlin.test.Test
import kotlin.test.assertFailsWith

class VulkanShaderProgramTest {

    @Test
    fun `bind is unsupported for Vulkan shader programs`() {
        val givenProgram = givenVulkanShaderProgram()

        assertFailsWith<UnsupportedOperationException> {
            givenProgram.bind()
        }
    }

    @Test
    fun `getUniformLocation is unsupported for Vulkan shader programs`() {
        val givenProgram = givenVulkanShaderProgram()

        assertFailsWith<UnsupportedOperationException> {
            givenProgram.getUniformLocation("transform")
        }
    }

    @Test
    fun `bindAttribute is unsupported for Vulkan shader programs`() {
        val givenProgram = givenVulkanShaderProgram()

        assertFailsWith<UnsupportedOperationException> {
            givenProgram.bindAttribute(0, "position")
        }
    }

    @Test
    fun `bindFragmentOutput is unsupported for Vulkan shader programs`() {
        val givenProgram = givenVulkanShaderProgram()

        assertFailsWith<UnsupportedOperationException> {
            givenProgram.bindFragmentOutput(0, "color")
        }
    }

    private fun givenVulkanShaderProgram(): VulkanShaderProgram = VulkanShaderProgram(emptyList())
}
