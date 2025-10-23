package org.lwjgl.input;

import org.lwjgl.Wrapper;
import org.lwjgl.LWJGLException;

// Caused by: java.lang.RuntimeException: java.lang.ClassNotFoundException: org.lwjgl.input.Mouse
//	at org.spongepowered.asm.mixin.transformer.MixinPreProcessorStandard.transformMethod(MixinPreProcessorStandard.java:682)
//	at org.spongepowered.asm.mixin.transformer.MixinPreProcessorStandard.transform(MixinPreProcessorStandard.java:670)
//	at org.spongepowered.asm.mixin.transformer.MixinPreProcessorStandard.attach(MixinPreProcessorStandard.java:267)
//	at org.spongepowered.asm.mixin.transformer.MixinPreProcessorStandard.createContextFor(MixinPreProcessorStandard.java:241)
//	at org.spongepowered.asm.mixin.transformer.MixinInfo.createContextFor(MixinInfo.java:1144)
//	at org.spongepowered.asm.mixin.transformer.MixinApplicatorStandard.apply(MixinApplicatorStandard.java:267)
//	at org.spongepowered.asm.mixin.transformer.TargetClassContext.applyMixins(TargetClassContext.java:353)
//	at org.spongepowered.asm.mixin.transformer.MixinTransformer.apply(MixinTransformer.java:724)
//	at org.spongepowered.asm.mixin.transformer.MixinTransformer.applyMixins(MixinTransformer.java:703)
//	at org.spongepowered.asm.mixin.transformer.MixinTransformer.transformClassBytes(MixinTransformer.java:509)
public class Mouse {

    public static int getX() {
        Wrapper.tick("Nirvana Mouse getX");
        return 0;
    }

    public static int getY() {
        Wrapper.tick("Nirvana Mouse getY");
        return 0;
    }

    public static void setGrabbed(boolean grab) {
        Wrapper.tick("Nirvana Mouse setGrabbed {}", grab);
    }

    public static void setCursorPosition(int new_x, int new_y) {
        Wrapper.tick("Nirvana Mouse setCursorPosition {}, {}", new_x, new_y);
    }

    public static boolean isCreated() {
        Wrapper.tick("Nirvana Mouse isCreated");
        return true;
    }

    public static boolean next() {
        Wrapper.tick("Nirvana Mouse next");
        return false;
    }

    public static int getDX() {
        Wrapper.tick("Nirvana Mouse getDX");
        return 0;
    }

    public static int getDY() {
        Wrapper.tick("Nirvana Mouse getDY");
        return 0;
    }

}
