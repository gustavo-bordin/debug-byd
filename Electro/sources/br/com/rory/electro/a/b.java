package br.com.rory.electro.a;

import com.rory.electro.p000native.NativeLoader;

/* loaded from: classes.dex */
public class b implements Runnable {
    private boolean a = true;

    static {
        NativeLoader.classesInit0(180);
    }

    @Override // java.lang.Runnable
    public native void run();
}
