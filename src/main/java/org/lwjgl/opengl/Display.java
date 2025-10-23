package org.lwjgl.opengl;

import org.lwjgl.Wrapper;
import org.lwjgl.LWJGLException;

import java.nio.ByteBuffer;
import java.util.Arrays;

public final class Display {

    public static void setVSyncEnabled(boolean sync) {
        Wrapper.tick("Nirvana Display setVSyncEnabled: " + sync);
    }

    public static int setIcon(ByteBuffer[] icons) {
        Wrapper.tick("Nirvana Display setIcon: " + Arrays.toString(icons));
        return 0;
    }

    public static void setResizable(boolean resizable) {
        Wrapper.tick("Nirvana Display setResizable: {}", resizable);
    }

    public static void setTitle(String newTitle) {
        Wrapper.tick("Nirvana Display setTitle: {}", newTitle);
    }

    public static void create(PixelFormat pixel_format) throws LWJGLException {
        Wrapper.tick("Nirvana Display create");
    }

    public static Drawable getDrawable() {
        Wrapper.tick("Nirvana Display getDrawable");
        return new SharedDrawable();
    }

    public static void processMessages() {
        Wrapper.tick("Nirvana Display processMessages");
    }

    public static int getWidth() {
        Wrapper.tick("Nirvana Display getWidth");
        return 1024;
    }

    public static int getHeight() {
        Wrapper.tick("Nirvana Display getHeight");
        return 1024;
    }

    public static void update() {
        Wrapper.tick("Nirvana Display update");
    }

    public static void sync(int fps) {
        Wrapper.tick("Nirvana Display sync");
    }

    public static boolean isCreated() {
        Wrapper.tick("Nirvana Display isCreated");
        return false;
    }

    public static boolean isActive() {
        Wrapper.tick("Nirvana Display isActive");
        return true;
    }

    public static boolean wasResized() {
        Wrapper.tick("Nirvana Display wasResized");
        return false;
    }

    public static DisplayMode getDisplayMode() {
        Wrapper.tick("Nirvana Display getDisplayMode");
        return new DisplayMode();
    }

    public static void setDisplayMode(DisplayMode mode) throws LWJGLException {
        Wrapper.tick("Nirvana Display setDisplayMode");
    }

    // 163 3
    public static boolean isFullscreen() {
        // java.lang.NoSuchMethodError: org.lwjgl.opengl.Display.isFullscreen()Z
        //	at com.netease.mc.mod.fullscreenpopup.proxy.ClientProxy.toggleFullScreen(ClientProxy.java:140)
        //	at com.netease.mc.mod.fullscreenpopup.handler.DrawScreenEventHandler.handleDrawScreenEvent(DrawScreenEventHandler.java:45)
        //	at net.minecraftforge.fml.common.eventhandler.ASMEventHandler_7_DrawScreenEventHandler_handleDrawScreenEvent_DrawScreenEvent.invoke(.dynamic)
        //	at net.minecraftforge.fml.common.eventhandler.ASMEventHandler.invoke(ASMEventHandler.java:55)
        //	at net.minecraftforge.fml.common.eventhandler.EventBus.post(EventBus.java:140)
        //	at net.minecraftforge.client.ForgeHooksClient.drawScreen(ForgeHooksClient.java:310)
        //	at net.minecraft.client.renderer.EntityRenderer.func_181560_a(EntityRenderer.java:1103)
        //	at net.minecraft.client.Minecraft.func_71411_J(Minecraft.java:1051)
        //	at net.minecraft.client.Minecraft.func_99999_d(Minecraft.java:349)
        //	at net.minecraft.client.main.Main.main(SourceFile:124)
        //	at sun.reflect.NativeMethodAccessorImpl.invoke0(Native Method)
        //	at sun.reflect.NativeMethodAccessorImpl.invoke(Unknown Source)
        //	at sun.reflect.DelegatingMethodAccessorImpl.invoke(Unknown Source)
        //	at java.lang.reflect.Method.invoke(Unknown Source)
        //	at net.minecraft.launchwrapper.Launch.launch(Launch.java:148)
        //	at net.minecraft.launchwrapper.Launch.main(Launch.java:28).
        Wrapper.tick("Nirvana Display isFullscreen");
        return false;
    }

}
