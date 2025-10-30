package br.com.rory.electro.database.b;

import com.rory.electro.p000native.NativeLoader;

/* loaded from: classes.dex */
public class a {
    private long a;
    private long b;
    private int c;
    private String d;

    static {
        NativeLoader.classesInit0(8);
    }

    public a(long j, long j2, int i, String str) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = str;
    }

    public native long a();

    public native int b();

    public native String c();
}
