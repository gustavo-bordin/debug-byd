package br.com.rory.electro.b.c.a;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class c implements br.com.rory.electro.b.c.b<String> {
    private static final Object a;

    static {
        NativeLoader.classesInit0(199);
        a = new Object();
    }

    @Override // br.com.rory.electro.b.c.b
    public native String a();

    @Override // br.com.rory.electro.b.c.b
    public native void a(Context context, PrintWriter printWriter, String str);
}
