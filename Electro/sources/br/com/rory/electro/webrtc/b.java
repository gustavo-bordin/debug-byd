package br.com.rory.electro.webrtc;

import com.rory.electro.p000native.NativeLoader;
import org.webrtc.SdpObserver;
import org.webrtc.SessionDescription;

/* loaded from: classes.dex */
public class b implements SdpObserver {
    static {
        NativeLoader.classesInit0(323);
    }

    @Override // org.webrtc.SdpObserver
    public native void onCreateFailure(String str);

    @Override // org.webrtc.SdpObserver
    public native void onCreateSuccess(SessionDescription sessionDescription);

    @Override // org.webrtc.SdpObserver
    public native void onSetFailure(String str);

    @Override // org.webrtc.SdpObserver
    public native void onSetSuccess();
}
