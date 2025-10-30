package br.com.rory.electro.c.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import br.com.rory.electro.c.a.d;
import br.com.rory.electro.common.MOG2Utils;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http.StatusLine;

/* loaded from: classes.dex */
public class e implements d.a {
    private static volatile e a;
    private static volatile boolean ah;
    private static volatile boolean ai;
    private static final Object b;
    private static final a g;
    private volatile boolean A;
    private ExecutorService B;
    private final AtomicBoolean C;
    private long D;
    private a E;
    private int F;
    private int G;
    private long H;
    private long I;
    private long J;
    private long K;
    private long L;
    private long M;
    private long N;
    private boolean O;
    private byte[] P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private MOG2Utils.a V;
    private byte[] W;
    private boolean X;
    private boolean Y;
    private float Z;
    private boolean aa;
    private long ab;
    private long ac;
    private int ad;
    private int ae;
    private long af;
    private int ag;
    private HandlerThread c;
    private Handler d;
    private boolean e;
    private int f;
    private Context h;
    private br.com.rory.electro.c.a.a.a.a i;
    private br.com.rory.electro.c.a.d j;
    private boolean k;
    private volatile boolean l;
    private br.com.rory.electro.c.a.a.b.a m;
    private ExecutorService n;
    private boolean o;
    private String p;
    private volatile boolean q;
    private ScheduledExecutorService r;
    private ScheduledFuture<?> s;
    private boolean t;
    private ScheduledExecutorService u;
    private ScheduledFuture<?> v;
    private ScheduledExecutorService w;
    private ScheduledFuture<?> x;
    private volatile long y;
    private volatile boolean z;

    /* renamed from: br.com.rory.electro.c.a.a.e$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        static {
            NativeLoader.classesInit0(5);
        }

        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$10, reason: invalid class name */
    class AnonymousClass10 implements Runnable {
        static {
            NativeLoader.classesInit0(300);
        }

        AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$11, reason: invalid class name */
    class AnonymousClass11 implements Runnable {
        static {
            NativeLoader.classesInit0(311);
        }

        AnonymousClass11() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$12, reason: invalid class name */
    class AnonymousClass12 implements Runnable {
        static {
            NativeLoader.classesInit0(310);
        }

        AnonymousClass12() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$13, reason: invalid class name */
    class AnonymousClass13 implements ThreadFactory {
        static {
            NativeLoader.classesInit0(313);
        }

        AnonymousClass13() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public native Thread newThread(Runnable runnable);
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$14, reason: invalid class name */
    class AnonymousClass14 implements ThreadFactory {
        static {
            NativeLoader.classesInit0(312);
        }

        AnonymousClass14() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public native Thread newThread(Runnable runnable);
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$15, reason: invalid class name */
    class AnonymousClass15 implements ThreadFactory {
        static {
            NativeLoader.classesInit0(305);
        }

        AnonymousClass15() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public native Thread newThread(Runnable runnable);
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$16, reason: invalid class name */
    class AnonymousClass16 implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;

        static {
            NativeLoader.classesInit0(304);
        }

        AnonymousClass16(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$17, reason: invalid class name */
    class AnonymousClass17 implements Runnable {
        final /* synthetic */ byte[] a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ long f;

        static {
            NativeLoader.classesInit0(StatusLine.HTTP_PERM_REDIRECT);
        }

        AnonymousClass17(byte[] bArr, int i, int i2, int i3, int i4, long j) {
            this.a = bArr;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = j;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$18, reason: invalid class name */
    class AnonymousClass18 implements Runnable {
        final /* synthetic */ byte[] a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;

        static {
            NativeLoader.classesInit0(306);
        }

        AnonymousClass18(byte[] bArr, int i, int i2, long j) {
            this.a = bArr;
            this.b = i;
            this.c = i2;
            this.d = j;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        static {
            NativeLoader.classesInit0(7);
        }

        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        static {
            NativeLoader.classesInit0(9);
        }

        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {
        static {
            NativeLoader.classesInit0(10);
        }

        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$5, reason: invalid class name */
    class AnonymousClass5 implements Runnable {
        static {
            NativeLoader.classesInit0(11);
        }

        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$6, reason: invalid class name */
    class AnonymousClass6 implements Runnable {
        static {
            NativeLoader.classesInit0(12);
        }

        AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$7, reason: invalid class name */
    class AnonymousClass7 implements Comparator<File> {
        static {
            NativeLoader.classesInit0(13);
        }

        AnonymousClass7() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public native int compare(File file, File file2);
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$8, reason: invalid class name */
    class AnonymousClass8 implements Runnable {
        static {
            NativeLoader.classesInit0(16);
        }

        AnonymousClass8() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.c.a.a.e$9, reason: invalid class name */
    class AnonymousClass9 implements Runnable {
        static {
            NativeLoader.classesInit0(18);
        }

        AnonymousClass9() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public enum a {
        LIVE_CAMERA,
        SESSION_REPLAY;

        static {
            NativeLoader.classesInit0(43);
        }

        public static native a valueOf(String str);

        public static native a[] values();
    }

    static {
        NativeLoader.classesInit0(124);
        b = new Object();
        g = a.LIVE_CAMERA;
    }

    private e() {
        this(g, 1);
    }

    private e(a aVar) {
        this(aVar, 1);
    }

    private e(a aVar, int i) {
        this.f = -1;
        this.k = false;
        this.l = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.t = false;
        this.y = 0L;
        this.z = false;
        this.A = false;
        this.C = new AtomicBoolean(false);
        this.D = 0L;
        this.G = 0;
        this.H = 0L;
        this.I = 0L;
        this.J = 0L;
        this.K = 0L;
        this.L = 0L;
        this.M = 0L;
        this.N = 0L;
        this.O = false;
        this.P = null;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = null;
        this.W = null;
        this.X = false;
        this.Y = true;
        this.Z = 0.0f;
        this.aa = false;
        this.ab = 0L;
        this.ac = 0L;
        this.ad = 0;
        this.ae = 0;
        this.af = 0L;
        this.ag = -1;
        this.E = aVar;
        this.F = i;
    }

    private native void A();

    /* JADX INFO: Access modifiers changed from: private */
    public native void B();

    /* JADX INFO: Access modifiers changed from: private */
    public native void C();

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void D();

    private native boolean E();

    private native void F();

    /* JADX INFO: Access modifiers changed from: private */
    public native void G();

    private native void H();

    /* JADX INFO: Access modifiers changed from: private */
    public native void I();

    private native void J();

    private native void K();

    /* JADX INFO: Access modifiers changed from: private */
    public native void L();

    private native List<File> a(File file);

    private native void a(float f);

    private native void a(long j);

    private native void a(File file, List<File> list);

    private native void a(byte[] bArr, int i, int i2);

    private native void a(byte[] bArr, int i, int i2, long j);

    private native boolean a(int i, int i2);

    public static native void b(Context context);

    /* JADX INFO: Access modifiers changed from: private */
    public native void b(String str);

    private native void b(byte[] bArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void b(byte[] bArr, int i, int i2, int i3, int i4, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void b(byte[] bArr, int i, int i2, long j);

    private native boolean b(File file);

    private native void c(String str);

    private native void c(byte[] bArr, int i, int i2);

    private native void c(byte[] bArr, int i, int i2, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void d(String str);

    public static native synchronized e e();

    static /* synthetic */ int m(e eVar) {
        int i = eVar.ae;
        eVar.ae = i + 1;
        return i;
    }

    private static final native String n();

    private native int o();

    private native int p();

    private native long q();

    /* JADX INFO: Access modifiers changed from: private */
    public native long r();

    private native float s();

    private native float t();

    private native float u();

    /* JADX INFO: Access modifiers changed from: private */
    public native int v();

    private native boolean w();

    private native void x();

    private native void y();

    private native void z();

    @Override // br.com.rory.electro.c.a.d.a
    public native String a();

    public native void a(Context context);

    protected native void a(String str);

    public native void a(Date date);

    @Override // br.com.rory.electro.c.a.d.a
    public native void a(byte[] bArr, int i, int i2, int i3, int i4, long j);

    @Override // br.com.rory.electro.c.a.d.a
    public native int b();

    @Override // br.com.rory.electro.c.a.d.a
    public native int c();

    public native synchronized void d();

    public native synchronized void f();

    public native synchronized void g();

    public native String h();

    public native int i();

    public native boolean j();

    protected native boolean k();

    public native void l();

    public native void m();
}
