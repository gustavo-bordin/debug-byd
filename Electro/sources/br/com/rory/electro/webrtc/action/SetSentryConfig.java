package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.c.a.a.e;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SetSentryConfig implements Action {

    /* renamed from: br.com.rory.electro.webrtc.action.SetSentryConfig$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ e val$sentryV3;

        static {
            NativeLoader.classesInit0(283);
        }

        AnonymousClass1(e eVar) {
            this.val$sentryV3 = eVar;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(314);
    }

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
