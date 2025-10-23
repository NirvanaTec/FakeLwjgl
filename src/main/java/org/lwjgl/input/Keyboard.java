package org.lwjgl.input;

import org.lwjgl.Wrapper;

public class Keyboard {

    public Keyboard() {
        Wrapper.tick("Nirvana Keyboard");
    }

    public static void enableRepeatEvents(boolean enable) {
        Wrapper.tick("Nirvana Keyboard enableRepeatEvents");
    }

    public static boolean isCreated() {
        Wrapper.tick("Nirvana Keyboard isCreated");
        return true;
    }

    public static synchronized String getKeyName(int key) {
        Wrapper.tick("Nirvana Keyboard getKeyName {}", key);
        return null;
    }

    public static boolean next() {
        Wrapper.tick("Nirvana Keyboard next");
        return false;
    }

    // 163 1
    public static boolean isKeyDown(int key) {
        // java.lang.NoSuchMethodError: org.lwjgl.input.Keyboard.isKeyDown(I)Z
        //	at com.netease.mc.mod.fullscreenpopup.handler.DrawScreenEventHandler.isCorrectKeyBinding(DrawScreenEventHandler.java:27) ~[DrawScreenEventHandler.class:?]
        //	at com.netease.mc.mod.fullscreenpopup.handler.DrawScreenEventHandler.handleDrawScreenEvent(DrawScreenEventHandler.java:41) ~[DrawScreenEventHandler.class:?]
        //	at net.minecraftforge.fml.common.eventhandler.ASMEventHandler_7_DrawScreenEventHandler_handleDrawScreenEvent_DrawScreenEvent.invoke(.dynamic) ~[?:?]
        //	at net.minecraftforge.fml.common.eventhandler.ASMEventHandler.invoke(ASMEventHandler.java:55) ~[ASMEventHandler.class:?]
        //	at net.minecraftforge.fml.common.eventhandler.EventBus.post(EventBus.java:140) [EventBus.class:?]
        //	at net.minecraftforge.client.ForgeHooksClient.drawScreen(ForgeHooksClient.java:308) [ForgeHooksClient.class:?]
        //	at net.minecraft.client.renderer.EntityRenderer.func_181560_a(EntityRenderer.java:1103) [bfk.class:?]
        //	at net.minecraft.client.Minecraft.func_71411_J(Minecraft.java:1051) [ave.class:?]
        //	at net.minecraft.client.Minecraft.func_99999_d(Minecraft.java:349) [ave.class:?]
        //	at net.minecraft.client.main.Main.main(SourceFile:124) [Main.class:?]
        //	at sun.reflect.NativeMethodAccessorImpl.invoke0(Native Method) ~[?:1.8.0_60]
        //	at sun.reflect.NativeMethodAccessorImpl.invoke(Unknown Source) ~[?:1.8.0_60]
        //	at sun.reflect.DelegatingMethodAccessorImpl.invoke(Unknown Source) ~[?:1.8.0_60]
        //	at java.lang.reflect.Method.invoke(Unknown Source) ~[?:1.8.0_60]
        //	at net.minecraft.launchwrapper.Launch.launch(Launch.java:148) [launchwrapper-1.12.jar:?]
        //	at net.minecraft.launchwrapper.Launch.main(Launch.java:28) [launchwrapper-1.12.jar:?]
        Wrapper.tick("Nirvana Keyboard isKeyDown {}", key);
        return false;
    }

}
