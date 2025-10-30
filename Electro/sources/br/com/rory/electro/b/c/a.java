package br.com.rory.electro.b.c;

import com.rory.electro.p000native.NativeLoader;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.Socket;

/* loaded from: classes.dex */
public class a {
    private Socket a;
    private PrintWriter b;
    private BufferedReader c;

    static {
        NativeLoader.classesInit0(182);
    }

    public a() {
        c();
    }

    public a(int i) {
        a(i);
    }

    private native void a(int i);

    private native void c();

    public native synchronized String a();

    public native synchronized String a(String str);

    public native synchronized void b();
}
