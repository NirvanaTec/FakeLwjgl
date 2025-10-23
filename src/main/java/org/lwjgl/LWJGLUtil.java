package org.lwjgl;

import java.security.AccessController;
import java.security.PrivilegedAction;

public class LWJGLUtil {

    public static final int PLATFORM_LINUX = 1;
    public static final int PLATFORM_MACOSX = 2;
    public static final int PLATFORM_WINDOWS = 3;
    private static final int PLATFORM;

    static {
        final String osName = getPrivilegedProperty();
        if (osName.startsWith("Windows"))
            PLATFORM = PLATFORM_WINDOWS;
        else if (osName.startsWith("Linux") || osName.startsWith("FreeBSD") || osName.startsWith("OpenBSD") || osName.startsWith("SunOS") || osName.startsWith("Unix"))
            PLATFORM = PLATFORM_LINUX;
        else if (osName.startsWith("Mac OS X") || osName.startsWith("Darwin"))
            PLATFORM = PLATFORM_MACOSX;
        else
            throw new LinkageError("Unknown platform: " + osName);
    }

    private static String getPrivilegedProperty() {
        return AccessController.doPrivileged((PrivilegedAction<String>) () -> System.getProperty("os.name"));
    }

    public static int getPlatform() {
        return PLATFORM;
    }


}
