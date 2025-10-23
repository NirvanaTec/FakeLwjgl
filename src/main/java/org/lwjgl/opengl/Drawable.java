package org.lwjgl.opengl;

import org.lwjgl.LWJGLException;

public interface Drawable {

    void releaseContext() throws LWJGLException;

    void makeCurrent() throws LWJGLException;

}