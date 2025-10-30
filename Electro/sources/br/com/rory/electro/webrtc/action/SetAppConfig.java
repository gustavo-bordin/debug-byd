package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SetAppConfig implements Action {

    /* renamed from: br.com.rory.electro.webrtc.action.SetAppConfig$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean val$avoidRebootRoutine;

        static {
            NativeLoader.classesInit0(70);
        }

        AnonymousClass1(boolean z) {
            this.val$avoidRebootRoutine = z;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(330);
    }

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
