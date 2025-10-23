package org.lwjgl.opengl;

import org.lwjgl.Wrapper;

public final class PixelFormat implements PixelFormatLWJGL {

    public PixelFormat withDepthBits(int depth) {
        Wrapper.tick("Nirvana PixelFormat withDepthBits " + depth);
        return this;
    }

}