package br.com.rory.electro.i;

import android.content.Context;
import android.os.PowerManager;
import com.rory.electro.p000native.NativeLoader;

/* loaded from: classes.dex */
public class k {
    private static PowerManager a;

    static {
        NativeLoader.classesInit0(370);
    }

    public static native Boolean a(Context context);

    public static native void b(Context context);

    public static native void c(Context context);

    public static native void d(Context context);

    private static native PowerManager e(Context context);
}
