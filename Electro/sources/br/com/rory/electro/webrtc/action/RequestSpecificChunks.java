package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class RequestSpecificChunks implements Action {
    private static final int CHUNK_SIZE = 49152;

    static {
        NativeLoader.classesInit0(178);
    }

    private static native String getTag();

    private native void sendError(d dVar, String str);

    private native void sendSpecificChunks(d dVar, String str, int[] iArr);

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
