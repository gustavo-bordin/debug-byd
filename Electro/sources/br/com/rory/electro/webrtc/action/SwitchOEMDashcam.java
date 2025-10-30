package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SwitchOEMDashcam implements Action {
    static {
        NativeLoader.classesInit0(353);
    }

    private native String getCDRString(boolean z);

    private static native String getTag();

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
