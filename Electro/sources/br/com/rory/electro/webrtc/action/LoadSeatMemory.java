package br.com.rory.electro.webrtc.action;

import android.content.Context;
import android.support.design.R;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoadSeatMemory implements Action {

    /* renamed from: br.com.rory.electro.webrtc.action.LoadSeatMemory$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ int val$position;
        final /* synthetic */ d val$socketIOManager;
        final /* synthetic */ String val$thisClassName;

        static {
            NativeLoader.classesInit0(404);
        }

        AnonymousClass1(String str, Context context, int i, d dVar) {
            this.val$thisClassName = str;
            this.val$context = context;
            this.val$position = i;
            this.val$socketIOManager = dVar;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(R.styleable.AppCompatTheme_windowMinWidthMinor);
    }

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
