package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.io.FileOutputStream;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UploadGif implements Action {
    private static final long UPLOAD_TIMEOUT_MS = 10000;
    private static String currentFileName = "";
    private static FileOutputStream currentFileStream;
    private static int expectedTotalChunks;
    private static boolean isCancelled;
    private static boolean isReceivingUpload;
    private static long lastChunkReceivedTime;
    private static boolean[] receivedChunks;
    private static File tempFile;

    static {
        NativeLoader.classesInit0(278);
    }

    private native String generateUniqueFileName(String str);

    private static native String getTag();

    private native void handleCancelUpload(d dVar);

    private native void handleChunkUpload(d dVar, JSONObject jSONObject);

    private native void handleEndUpload(Context context, d dVar, JSONObject jSONObject);

    private native void handleStartUpload(d dVar, JSONObject jSONObject);

    private native boolean isValidGifFile(byte[] bArr);

    private native boolean isValidGifFileFromPath(String str);

    private native void resetUploadState();

    private native void sendChunkAckResponse(d dVar);

    private native void sendCompleteResponse(d dVar, String str);

    private native void sendErrorResponse(d dVar, String str);

    private native void sendStartAckResponse(d dVar);

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
