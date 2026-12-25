package org.saar.rhi.shader

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ShaderSourceTest {

    @Test
    fun `load reads the file through the source loader and remembers its name`() {
        val givenPath = "/shaders/test/root.glsl"

        val actual = ShaderSource.load(givenPath)

        val expectedName = givenPath
        assertEquals(expectedName, actual.name)
        assertTrue(actual.code.contains("float libraryValue();"))
        assertTrue(actual.code.contains("float libraryValue() { return 1.0; }"))
        assertFalse(actual.code.contains("#include"))
    }

    @Test
    fun `fromString wraps inline code with the default name`() {
        val givenCode = "void main() {}"

        val actual = ShaderSource.fromString(givenCode)

        val expected = givenShaderSource(givenCode)
        assertEquals(expected, actual)
    }

    @Test
    fun `withVersion prepends the version directive and preserves the name`() {
        val givenSource = givenShaderSource("void main() {}", "inline.glsl")

        val actual = givenSource.withVersion(GlslVersion.V450)

        val expected = "#version 450 \nvoid main() {}"
        assertEquals(expected, actual.code)
        assertEquals("inline.glsl", actual.name)
    }

    private fun givenShaderSource(code: String, name: String = "<inline>"): ShaderSource {
        return ShaderSource(code, name)
    }
}
