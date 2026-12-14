package org.schabi.newpipe;

public class NativeProxy {
    static {
        System.loadLibrary("ciadpi");
    }

    public static native void start(String args);
}
