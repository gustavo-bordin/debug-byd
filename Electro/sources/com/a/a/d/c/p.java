package com.a.a.d.c;

import android.net.Uri;
import java.io.File;

/* loaded from: classes.dex */
public class p<T> implements l<String, T> {
    private final l<Uri, T> a;

    public p(l<Uri, T> lVar) {
        this.a = lVar;
    }

    private static Uri a(String str) {
        return Uri.fromFile(new File(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // com.a.a.d.c.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.a.a.d.a.c<T> a(java.lang.String r3, int r4, int r5) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L8
            r2 = 0
            return r2
        L8:
            java.lang.String r0 = "/"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto L15
        L10:
            android.net.Uri r3 = a(r3)
            goto L21
        L15:
            android.net.Uri r0 = android.net.Uri.parse(r3)
            java.lang.String r1 = r0.getScheme()
            if (r1 != 0) goto L20
            goto L10
        L20:
            r3 = r0
        L21:
            com.a.a.d.c.l<android.net.Uri, T> r2 = r2.a
            com.a.a.d.a.c r2 = r2.a(r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.c.p.a(java.lang.String, int, int):com.a.a.d.a.c");
    }
}
