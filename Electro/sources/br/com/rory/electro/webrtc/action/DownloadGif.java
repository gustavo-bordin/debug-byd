package br.com.rory.electro.webrtc.action;

import android.content.Context;
import android.os.AsyncTask;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DownloadGif implements Action {
    private static DownloadTask currentDownloadTask;
    private static boolean isCancelled;
    private static boolean isDownloading;

    private class DownloadTask extends AsyncTask<String, Integer, String> {
        private String fileName;
        private d socketIOManager;

        static {
            NativeLoader.classesInit0(288);
        }

        public DownloadTask(d dVar, String str) {
            this.socketIOManager = dVar;
            this.fileName = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public native String doInBackground(String... strArr);

        @Override // android.os.AsyncTask
        protected native void onCancelled();

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public native void onPostExecute(String str);

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public native void onProgressUpdate(Integer... numArr);
    }

    static {
        NativeLoader.classesInit0(155);
    }

    private native String getBaseUrl(Context context);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getTag();

    private native void handleCancelDownload(d dVar);

    /* JADX INFO: Access modifiers changed from: private */
    public native void resetDownloadState();

    /* JADX INFO: Access modifiers changed from: private */
    public native void sendCompleteResponse(d dVar, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void sendErrorResponse(d dVar, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void sendProgressResponse(d dVar, int i);

    private native void sendStartAckResponse(d dVar);

    private native void startDownload(Context context, d dVar, String str, String str2);

    @Override // br.com.rory.electro.webrtc.action.Action
    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
