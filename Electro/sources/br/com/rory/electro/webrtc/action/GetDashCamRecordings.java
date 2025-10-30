package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.webrtc.a.a;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public class GetDashCamRecordings extends a {
    static {
        NativeLoader.classesInit0(298);
    }

    @Override // br.com.rory.electro.webrtc.a.a
    protected native void beforeExecute(Context context, Date date);

    @Override // br.com.rory.electro.webrtc.a.a
    protected native String getActionName();

    @Override // br.com.rory.electro.webrtc.a.a
    protected native List<File> getAllRecordingDirectories(Context context, Date date);

    @Override // br.com.rory.electro.webrtc.a.a
    protected native File getRecordingDirectory(Context context, Date date);
}
