package org.lwjgl.openal;

import org.lwjgl.Wrapper;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public final class AL10 {

    public static int alGetError() {
        Wrapper.tick("Nirvana AL10 alGetError");
        return 0;
    }

    public static void alListener(int pname, FloatBuffer value) {
        Wrapper.tick("Nirvana AL10 alListener {} {}", pname, value.toString());
    }


    public static void alDopplerFactor(float value) {
        Wrapper.tick("Nirvana AL10 alDopplerFactor {}", value);
    }

    public static void alDopplerVelocity(float value) {
        Wrapper.tick("Nirvana AL10 alDopplerVelocity {}", value);
    }

    public static void alGenSources(IntBuffer sources) {
        Wrapper.tick("Nirvana AL10 alGenSources {}", sources.toString());
    }

    public static void alSourcef(int source, int pname, float value) {
        Wrapper.tick("Nirvana AL10 alSourcef {} {}, {}", source, pname, value);
    }

    public static void alListenerf(int pname, float value) {
        Wrapper.tick("Nirvana AL10 alListenerf {} {}", pname, value);
    }

    public static void alSourceStop(IntBuffer sources) {
        Wrapper.tick("Nirvana AL10 alSourceStop[IntBuffer] {}", sources.toString());
    }

    public static void alSourceStop(int source) {
        Wrapper.tick("Nirvana AL10 alSourceStop[int] {}", source);
    }

    public static int alGetSourcei(int source, int pname) {
        Wrapper.tick("Nirvana AL10 alGetSourcei {} {}", source, pname);
        return 0;
    }

    public static void alDeleteSources(IntBuffer sources) {
        Wrapper.tick("Nirvana AL10 alDeleteSources {}", sources.toString());
    }

    public static void alSource(int source, int pname, FloatBuffer value) {
        Wrapper.tick("Nirvana AL10 alSource {} {}, {}", source, pname, value.toString());
    }

    public static void alSourcei(int source, int pname, int value) {
        Wrapper.tick("Nirvana AL10 alSourcei {} {}, {}", source, pname, value);
    }

    public static void alSourcePlay(int source) {
        Wrapper.tick("Nirvana AL10 alSourcePlay {}", source);
    }

    public static void alGenBuffers(IntBuffer buffers) {
        Wrapper.tick("Nirvana AL10 alGenBuffers {}", buffers.toString());
    }

    public static void alBufferData(int buffer, int format, ByteBuffer data, int freq) {
        Wrapper.tick("Nirvana AL10 alBufferData {} {}, {}, {}", buffer, format, data.toString(), freq);
    }

    public static void alSourceQueueBuffers(int source, IntBuffer buffers) {
        Wrapper.tick("Nirvana AL10 alSourceQueueBuffers {} {}", source, buffers.toString());
    }

}