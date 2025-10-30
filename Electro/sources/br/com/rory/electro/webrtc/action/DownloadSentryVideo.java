package br.com.rory.electro.webrtc.action;

import android.content.Context;
import android.support.v4.media.TransportMediator;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DownloadSentryVideo implements Action {
    private static final int CHUNK_SIZE = 65536;
    private static File currentFile = null;
    private static String currentFilePath = "";
    private static ExecutorService executor;
    private static volatile boolean isCancelled;

    /* renamed from: br.com.rory.electro.webrtc.action.DownloadSentryVideo$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$filePath;
        final /* synthetic */ d val$socketIOManager;

        static {
            NativeLoader.classesInit0(TransportMediator.KEYCODE_MEDIA_PAUSE);
        }

        AnonymousClass1(d dVar, String str) {
            this.val$socketIOManager = dVar;
            this.val$filePath = str;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(194);
        executor = Executors.newSingleThreadExecutor();
    }

    public static native void cancelDownload();

    public static native int getChunkSize();

    public static native File getCurrentFile();

    private static native String getTag();

    /* JADX INFO: Access modifiers changed from: private */
    public native void prepareVideoDownload(d dVar, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void sendError(d dVar, String str);

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
