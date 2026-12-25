package org.saar.lwjgl.opengl.utils;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GL40;
import org.saar.lwjgl.opengl.constants.DataType;
import org.saar.rhi.inputassembly.PrimitiveTopology;

public final class GlRendering {

    private GlRendering() {

    }

    /**
     * Draws the bound vao using only his array buffers
     *
     * @param topology the topology
     * @param first    the first vertex
     * @param count    the number of vertices
     */
    public static void drawArrays(PrimitiveTopology topology, int first, int count) {
        final int mode = glTopology(topology);
        GL11.glDrawArrays(mode, first, count);
    }

    /**
     * Draws the bound vao using his array buffers and element buffer (indices)
     *
     * @param topology the topology
     * @param count    the number of vertices
     * @param type     the type of the indices
     * @param indices  the number of the indices
     */
    public static void drawElements(PrimitiveTopology topology, int count, DataType type, long indices) {
        final int mode = glTopology(topology);
        GL11.glDrawElements(mode, count, type.get(), indices);
    }

    /**
     * Draws the bound vao multiple times using only his array buffers
     *
     * @param topology  the topology
     * @param first     the first vertex
     * @param count     the number of vertices
     * @param instances the number of instances
     */
    public static void drawArraysInstanced(PrimitiveTopology topology, int first, int count, int instances) {
        final int mode = glTopology(topology);
        GL31.glDrawArraysInstanced(mode, first, count, instances);
    }

    /**
     * Draws the bound vao multiple times using his array buffers and element buffer (indices)
     *
     * @param topology  the topology
     * @param count     the number of vertices
     * @param type      the type of the indices
     * @param indices   the number of the indices
     * @param instances the number of instances
     */
    public static void drawElementsInstanced(PrimitiveTopology topology, int count, DataType type, long indices, int instances) {
        final int mode = glTopology(topology);
        GL31.glDrawElementsInstanced(mode, count, type.get(), indices, instances);
    }

    private static int glTopology(PrimitiveTopology topology) {
        return switch (topology) {
            case POINT_LIST -> GL11.GL_POINTS;
            case LINE_LIST -> GL11.GL_LINES;
            case LINE_STRIP -> GL11.GL_LINE_STRIP;
            case TRIANGLE_LIST -> GL11.GL_TRIANGLES;
            case TRIANGLE_STRIP -> GL11.GL_TRIANGLE_STRIP;
            case TRIANGLE_FAN -> GL11.GL_TRIANGLE_FAN;
            case LINE_LIST_ADJACENCY -> GL32.GL_LINES_ADJACENCY;
            case LINE_STRIP_ADJACENCY -> GL32.GL_LINE_STRIP_ADJACENCY;
            case TRIANGLE_LIST_ADJACENCY -> GL32.GL_TRIANGLES_ADJACENCY;
            case TRIANGLE_STRIP_ADJACENCY -> GL32.GL_TRIANGLE_STRIP_ADJACENCY;
            case PATCH_LIST -> GL40.GL_PATCHES;
        };
    }
}
