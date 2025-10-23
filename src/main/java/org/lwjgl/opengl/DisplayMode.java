package org.lwjgl.opengl;

import org.lwjgl.Wrapper;

public final class DisplayMode {

    public DisplayMode() {
        Wrapper.tick("Nirvana DisplayMode");
    }

    public DisplayMode(int width, int height) {
        Wrapper.tick("Nirvana DisplayMode[int] {}, {}", width, height);
    }

    public int getFrequency() {
        Wrapper.tick("Nirvana DisplayMode getFrequency");
        return 0;
    }

}
