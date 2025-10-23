package org.lwjgl;

public class Wrapper {

    static {
        info("Nirvana Lwjgl-2.9.4-nightly-20150209");
    }

    public static void tick(String msg, Object... args) {

    }

    public static void info(String msg, Object... args) {
        if (msg == null) {
            return;
        }
        Object[] processedArgs = new Object[args.length];
        for (int i = 0; i < args.length; i++) {
            processedArgs[i] = (args[i] != null) ? args[i] : "NULL";
        }
        String formattedMessage = String.format(msg.replace("{}", "%s"), processedArgs);
        System.out.println(formattedMessage);
    }

}
