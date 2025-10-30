package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GetDashCamThumbnail implements Action {
    static {
        NativeLoader.classesInit0(383);
    }

    private native String extractThumbnail(String str);

    private static native String getTag();

    private native void sendErrorResponse(d dVar, String str, String str2);

    private native void sendSuccessResponse(d dVar, String str, String str2);

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
