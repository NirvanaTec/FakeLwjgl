package org.lwjgl.openal;

import org.lwjgl.Wrapper;
import org.lwjgl.LWJGLException;

public final class AL {

    public static void create() throws LWJGLException {
        Wrapper.tick("Nirvana AL create");
    }

    public static void destroy() {
        Wrapper.tick("Nirvana AL destroy");
    }

}