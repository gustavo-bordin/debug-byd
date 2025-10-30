package br.com.rory.electro.database.b;

import com.rory.electro.p000native.NativeLoader;

/* loaded from: classes.dex */
public class b {
    private int a;
    private int b;

    static {
        NativeLoader.classesInit0(6);
    }

    public b(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public native int a();

    public native int b();
}
