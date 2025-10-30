package br.com.rory.electro.c.a.a;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.support.design.R;
import br.com.rory.electro.c.a.i;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public abstract class a {
    private long A;
    private MediaFormat H;
    private boolean I;
    private MediaCodec J;
    private MediaCodec K;
    private MediaFormat L;
    private volatile boolean M;
    private int N;
    private int O;
    private br.com.rory.electro.c.a.b.d P;
    private br.com.rory.electro.c.a.b.e Q;
    protected int a;
    protected int b;
    protected int c;
    protected String d;
    protected String e;
    protected Context f;
    protected br.com.rory.electro.e.a g;
    protected boolean h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private ExecutorService s;
    private i t;
    private br.com.rory.electro.c.a.c.f u;
    private MediaCodec v;
    private MediaMuxer w;
    private boolean x;
    private int y;
    private String z;
    private volatile boolean p = false;
    private int q = 0;
    private boolean r = false;
    private long B = -1;
    private long C = -1;
    private long D = 0;
    private long E = -1;
    private long F = -1;
    private long G = 0;

    /* renamed from: br.com.rory.electro.c.a.a.a$1, reason: invalid class name */
    class AnonymousClass1 implements br.com.rory.electro.c.a.b {
        final /* synthetic */ int[] a;
        final /* synthetic */ CountDownLatch b;

        static {
            NativeLoader.classesInit0(326);
        }

        AnonymousClass1(int[] iArr, CountDownLatch countDownLatch) {
            this.a = iArr;
            this.b = countDownLatch;
        }

        @Override // br.com.rory.electro.c.a.b
        public native void a(i iVar, byte[] bArr, int i, int i2, int i3, int i4, int i5, long j);

        @Override // br.com.rory.electro.c.a.b
        public native void a(i iVar, byte[] bArr, int i, int i2, int i3, int i4, long j);
    }

    /* renamed from: br.com.rory.electro.c.a.a.a$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ CountDownLatch a;

        static {
            NativeLoader.classesInit0(327);
        }

        AnonymousClass2(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.a$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        static {
            NativeLoader.classesInit0(328);
        }

        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(R.styleable.AppCompatTheme_windowNoTitle);
    }

    private native void a(MediaFormat mediaFormat);

    private native File b(Context context);

    protected static native String b();

    /* JADX INFO: Access modifiers changed from: private */
    public native void b(String str);

    private native int c(String str);

    protected static native String c();

    private native void c(int i);

    private native int d(String str);

    private static final native String n();

    private native void o();

    /* JADX INFO: Access modifiers changed from: private */
    public native void p();

    private native String q();

    protected native int a(int i);

    protected abstract br.com.rory.electro.c.a.c.f a(br.com.rory.electro.c.a.c.f fVar);

    protected native File a(Context context, int i);

    protected abstract String a();

    protected native String a(Context context, int i, int i2);

    protected native String a(Context context, int i, int i2, int i3);

    protected native String a(Context context, String str);

    public native void a(Context context);

    protected native void a(String str);

    protected native int b(int i);

    protected native String b(Context context, int i, int i2);

    protected native int d();

    protected native synchronized boolean e();

    public native synchronized void f();

    protected native boolean g();

    protected native File h();

    protected abstract String i();

    protected abstract int j();

    protected abstract int k();

    protected native String l();

    protected native void m();
}
