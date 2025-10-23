package org.lwjgl;

public final class Sys {

    public static long getTime() {
        // 	at net.minecraft.client.Minecraft.func_71386_F(Minecraft.java:2756)
        //	at net.minecraft.client.main.Main.main(SourceFile:41)
        return System.currentTimeMillis() & 0x7FFFFFFFFFFFFFFFL;
    }

    public static long getTimerResolution() {
        // 	at net.minecraft.client.Minecraft.func_71386_F(Minecraft.java:2756)
        //	at net.minecraft.client.main.Main.main(SourceFile:41)
        return 1000;
    }

    public static String getVersion() {
        // 	LWJGL: ~~ERROR~~ NoSuchMethodError: org.lwjgl.Sys.getVersion()Ljava/lang/String;
        return "F2.9.4";
    }

}
