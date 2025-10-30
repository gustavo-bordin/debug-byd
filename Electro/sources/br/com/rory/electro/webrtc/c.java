package br.com.rory.electro.webrtc;

import android.content.Context;
import br.com.rory.electro.c.a.a.d;
import br.com.rory.electro.c.a.a.f;
import br.com.rory.electro.c.a.a.g;
import com.rory.electro.p000native.NativeLoader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONArray;
import org.webrtc.DataChannel;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.MediaConstraints;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SessionDescription;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* loaded from: classes.dex */
public class c implements d, g {
    private PeerConnectionFactory a;
    private PeerConnection b;
    private MediaConstraints c;
    private DataChannel d;
    private EglBase e;
    private SurfaceTextureHelper f;
    private VideoSource g;
    private VideoTrack h;
    private ExecutorService i;
    private br.com.rory.electro.c.a.a.c j;
    private f k;
    private Context l;
    private br.com.rory.electro.k.a.d m;
    private String n;
    private boolean o = false;
    private int p = 1;
    private boolean q = false;

    /* renamed from: br.com.rory.electro.webrtc.c$1, reason: invalid class name */
    class AnonymousClass1 implements ThreadFactory {
        static {
            NativeLoader.classesInit0(234);
        }

        AnonymousClass1() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public native Thread newThread(Runnable runnable);
    }

    /* renamed from: br.com.rory.electro.webrtc.c$2, reason: invalid class name */
    class AnonymousClass2 extends a {
        static {
            NativeLoader.classesInit0(247);
        }

        AnonymousClass2() {
        }

        @Override // br.com.rory.electro.webrtc.a, org.webrtc.PeerConnection.Observer
        public native void onConnectionChange(PeerConnection.PeerConnectionState peerConnectionState);

        @Override // br.com.rory.electro.webrtc.a, org.webrtc.PeerConnection.Observer
        public native void onIceCandidate(IceCandidate iceCandidate);

        @Override // br.com.rory.electro.webrtc.a, org.webrtc.PeerConnection.Observer
        public native void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState);
    }

    /* renamed from: br.com.rory.electro.webrtc.c$3, reason: invalid class name */
    class AnonymousClass3 extends b {
        static {
            NativeLoader.classesInit0(246);
        }

        AnonymousClass3() {
        }

        @Override // br.com.rory.electro.webrtc.b, org.webrtc.SdpObserver
        public native void onCreateSuccess(SessionDescription sessionDescription);
    }

    /* renamed from: br.com.rory.electro.webrtc.c$4, reason: invalid class name */
    class AnonymousClass4 extends b {
        static {
            NativeLoader.classesInit0(252);
        }

        AnonymousClass4() {
        }

        @Override // br.com.rory.electro.webrtc.b, org.webrtc.SdpObserver
        public native void onCreateSuccess(SessionDescription sessionDescription);
    }

    /* renamed from: br.com.rory.electro.webrtc.c$5, reason: invalid class name */
    class AnonymousClass5 implements DataChannel.Observer {
        static {
            NativeLoader.classesInit0(249);
        }

        AnonymousClass5() {
        }

        @Override // org.webrtc.DataChannel.Observer
        public native void onBufferedAmountChange(long j);

        @Override // org.webrtc.DataChannel.Observer
        public native void onMessage(DataChannel.Buffer buffer);

        @Override // org.webrtc.DataChannel.Observer
        public native void onStateChange();
    }

    /* renamed from: br.com.rory.electro.webrtc.c$6, reason: invalid class name */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ byte[] a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;

        static {
            NativeLoader.classesInit0(244);
        }

        AnonymousClass6(byte[] bArr, int i, int i2, long j) {
            this.a = bArr;
            this.b = i;
            this.c = i2;
            this.d = j;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.webrtc.c$7, reason: invalid class name */
    class AnonymousClass7 implements Runnable {
        static {
            NativeLoader.classesInit0(242);
        }

        AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(324);
    }

    public c(Context context, br.com.rory.electro.k.a.d dVar, String str) {
        this.l = context;
        this.m = dVar;
        this.n = str;
        this.j = new br.com.rory.electro.c.a.a.c(context, str);
        this.j.a(this);
        this.k = new f(context, str + "_video");
        this.k.a(this);
        a(br.com.rory.electro.i.b.a());
    }

    private native void a(EglBase eglBase);

    /* JADX INFO: Access modifiers changed from: private */
    public native void b(IceCandidate iceCandidate);

    /* JADX INFO: Access modifiers changed from: private */
    public native void b(SessionDescription sessionDescription);

    /* JADX INFO: Access modifiers changed from: private */
    public native void b(byte[] bArr, int i, int i2, long j);

    private static native String l();

    private native void m();

    private native void n();

    @Override // br.com.rory.electro.c.a.a.g
    public native void a();

    public native void a(int i);

    @Override // br.com.rory.electro.c.a.a.d, br.com.rory.electro.c.a.a.g
    public native void a(String str);

    public native void a(JSONArray jSONArray);

    public native void a(IceCandidate iceCandidate);

    public native void a(SessionDescription sessionDescription);

    @Override // br.com.rory.electro.c.a.a.d, br.com.rory.electro.c.a.a.g
    public native void a(byte[] bArr, int i, int i2, long j);

    @Override // br.com.rory.electro.c.a.a.g
    public native void b();

    public native void b(String str);

    public native void c();

    public native boolean c(String str);

    public native void d();

    public native boolean e();

    public native void f();

    public native void g();

    public native void h();

    public native void i();

    public native void j();

    public native void k();
}
