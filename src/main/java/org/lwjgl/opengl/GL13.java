package org.lwjgl.opengl;

import org.lwjgl.Wrapper;

public final class GL13 {

    public static void glClientActiveTexture(int texture) {
        Wrapper.tick("Nirvana GL13 glClientActiveTexture {}", texture);
    }

    public static void glActiveTexture(int texture) {
        Wrapper.tick("Nirvana GL13 glActiveTexture {}", texture);
    }

    public static void glMultiTexCoord2f(int target, float s, float t) {
        Wrapper.tick("Nirvana GL13 glMultiTexCoord2f {} {} {}", target, s, t);
    }

}