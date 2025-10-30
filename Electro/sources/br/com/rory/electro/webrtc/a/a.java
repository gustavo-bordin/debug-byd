package br.com.rory.electro.webrtc.a;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import br.com.rory.electro.webrtc.action.Action;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class a implements Action {

    /* renamed from: br.com.rory.electro.webrtc.a.a$1, reason: invalid class name */
    class AnonymousClass1 implements Comparator<File> {
        static {
            NativeLoader.classesInit0(17);
        }

        AnonymousClass1() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public native int compare(File file, File file2);
    }

    static {
        NativeLoader.classesInit0(42);
    }

    private static native String getLOG_TAG();

    private native long getVideoDuration(String str);

    private native boolean isToday(Date date);

    protected native void beforeExecute(Context context, Date date);

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);

    protected abstract String getActionName();

    protected abstract List<File> getAllRecordingDirectories(Context context, Date date);

    protected abstract File getRecordingDirectory(Context context, Date date);
}
