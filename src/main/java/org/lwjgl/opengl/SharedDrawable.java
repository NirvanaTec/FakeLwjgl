package org.lwjgl.opengl;

import org.lwjgl.Wrapper;
import org.lwjgl.LWJGLException;

public final class SharedDrawable extends DrawableGL {

    public SharedDrawable() {
        Wrapper.tick("Nirvana SharedDrawable");
    }

    public SharedDrawable(final Drawable drawable) throws LWJGLException {
        Wrapper.tick("Nirvana SharedDrawable {}", drawable);
    }

    @Override
    public void releaseContext() throws LWJGLException {
        Wrapper.tick("Nirvana SharedDrawable releaseContext");
    }

    @Override
    public void makeCurrent() throws LWJGLException {
        Wrapper.tick("Nirvana SharedDrawable makeCurrent");
    }

}