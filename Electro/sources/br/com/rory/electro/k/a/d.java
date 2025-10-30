package br.com.rory.electro.k.a;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import io.socket.client.Socket;
import io.socket.emitter.Emitter;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {
    private Socket a;
    private Context b;
    private String c;
    private int d;
    private br.com.rory.electro.webrtc.c e;
    private volatile boolean f = true;

    /* renamed from: br.com.rory.electro.k.a.d$1, reason: invalid class name */
    class AnonymousClass1 implements Emitter.Listener {
        final /* synthetic */ String a;

        static {
            NativeLoader.classesInit0(205);
        }

        AnonymousClass1(String str) {
            this.a = str;
        }

        @Override // io.socket.emitter.Emitter.Listener
        public native void call(Object... objArr);
    }

    /* renamed from: br.com.rory.electro.k.a.d$2, reason: invalid class name */
    class AnonymousClass2 implements Emitter.Listener {
        final /* synthetic */ d a;
        final /* synthetic */ String b;

        static {
            NativeLoader.classesInit0(206);
        }

        AnonymousClass2(d dVar, String str) {
            this.a = dVar;
            this.b = str;
        }

        @Override // io.socket.emitter.Emitter.Listener
        public native void call(Object... objArr);
    }

    /* renamed from: br.com.rory.electro.k.a.d$3, reason: invalid class name */
    class AnonymousClass3 implements Emitter.Listener {
        static {
            NativeLoader.classesInit0(132);
        }

        AnonymousClass3() {
        }

        @Override // io.socket.emitter.Emitter.Listener
        public native void call(Object... objArr);
    }

    /* renamed from: br.com.rory.electro.k.a.d$4, reason: invalid class name */
    class AnonymousClass4 implements Emitter.Listener {
        static {
            NativeLoader.classesInit0(134);
        }

        AnonymousClass4() {
        }

        @Override // io.socket.emitter.Emitter.Listener
        public native void call(Object... objArr);
    }

    /* renamed from: br.com.rory.electro.k.a.d$5, reason: invalid class name */
    class AnonymousClass5 implements Emitter.Listener {
        final /* synthetic */ String a;

        static {
            NativeLoader.classesInit0(136);
        }

        AnonymousClass5(String str) {
            this.a = str;
        }

        @Override // io.socket.emitter.Emitter.Listener
        public native void call(Object... objArr);
    }

    static {
        NativeLoader.classesInit0(24);
    }

    public d(Context context) {
        this.b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void a(String str, Object obj);

    public native void a(String str);

    public native void a(String str, JSONObject jSONObject);

    public native void a(boolean z);

    public native boolean a();

    public native boolean a(JSONObject jSONObject);

    public native br.com.rory.electro.webrtc.c b();

    public native void b(String str);

    public native void b(JSONObject jSONObject);

    public native void c(JSONObject jSONObject);
}
