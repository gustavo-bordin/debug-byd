package br.com.rory.electro.i;

import com.rory.electro.p000native.NativeLoader;
import org.webrtc.EglBase;

/* loaded from: classes.dex */
public class b {
    private static EglBase a;

    static {
        NativeLoader.classesInit0(390);
    }

    public static native EglBase a();
}
