package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SwitchLiveCam implements Action {
    static {
        NativeLoader.classesInit0(20);
    }

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
