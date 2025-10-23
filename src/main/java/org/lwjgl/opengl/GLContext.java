package org.lwjgl.opengl;

import org.lwjgl.Wrapper;

public final class GLContext {

    public static ContextCapabilities getCapabilities() {
        Wrapper.tick("Nirvana GLContext getCapabilities");
        return new ContextCapabilities();
    }

}
