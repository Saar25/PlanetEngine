package org.saar.rhi.shader

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class GlslSourceLoaderTest {

    @Test
    fun `loadSource keeps only the root version and orders headers before body and sources after`() {
        val givenPath = "/shaders/test/root.glsl"

        val actual = GlslSourceLoader.loadSource(givenPath)
            .lines()
            .filter { it.isNotBlank() }

        val expected = listOf(
            "#version 450 core",
            "float libraryValue();",
            "void main() {}",
            "float libraryValue() { return 1.0; }",
        )
        assertEquals(expected, actual)
    }

    @Test
    fun `loadSource resolves nested includes and drops their version directives`() {
        val givenPath = "/shaders/test/nested/root.glsl"

        val actual = GlslSourceLoader.loadSource(givenPath)
            .lines()
            .filter { it.isNotBlank() }

        val expected = listOf(
            "#version 450 core",
            "float outerValue();",
            "float innerValue();",
            "float outerValue() { return innerValue(); }",
            "float innerValue() { return 2.0; }",
        )
        assertEquals(expected, actual)
    }

    @Test
    fun `loadSource ignores a missing header include`() {
        val givenPath = "/shaders/test/missing-header.glsl"

        val actual = GlslSourceLoader.loadSource(givenPath)
            .lines()
            .filter { it.isNotBlank() }

        val expected = listOf(
            "#version 450 core",
            "void main() {}",
            "float noHeaderValue() { return 3.0; }",
        )
        assertEquals(expected, actual)
    }

    @Test
    fun `loadSource throws when a source include is missing`() {
        val givenPath = "/shaders/test/missing-source.glsl"

        val actual = assertFailsWith<ShaderLoaderException> {
            GlslSourceLoader.loadSource(givenPath)
        }

        val expectedPath = "/shaders/test/does-not-exist.source.glsl"
        assertTrue(actual.message?.contains(expectedPath) == true)
    }

    @Test
    fun `loadSource throws on circular includes`() {
        val givenPath = "/shaders/test/circular/root.glsl"

        val actual = assertFailsWith<ShaderLoaderException> {
            GlslSourceLoader.loadSource(givenPath)
        }

        val expectedPrefix = "Circular dependency"
        assertTrue(actual.message?.startsWith(expectedPrefix) == true)
    }
}
