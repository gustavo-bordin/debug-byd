package br.com.rory.electro.i;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.net.Socket;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l {
    private Context a;
    private Socket b;
    private Thread c;
    private Thread d;
    private long f = 0;
    private boolean e = false;

    /* renamed from: br.com.rory.electro.i.l$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {

        /* renamed from: br.com.rory.electro.i.l$1$1, reason: invalid class name and collision with other inner class name */
        class RunnableC00161 implements Runnable {
            static {
                NativeLoader.classesInit0(295);
            }

            RunnableC00161() {
            }

            @Override // java.lang.Runnable
            public native void run();
        }

        static {
            NativeLoader.classesInit0(133);
        }

        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.i.l$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        static {
            NativeLoader.classesInit0(131);
        }

        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(372);
    }

    public l(Context context) {
        this.a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native String e();

    /* JADX INFO: Access modifiers changed from: private */
    public static native int f();

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void g();

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void h();

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void i();

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void j();

    public native synchronized void a();

    public native void a(String str, JSONObject jSONObject);

    public native synchronized void b();

    public native synchronized void c();
}
