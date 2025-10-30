package com.a.a.a;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
class b implements Closeable {
    private final InputStream a;
    private final Charset b;
    private byte[] c;
    private int d;
    private int e;

    public b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(c.a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.a = inputStream;
        this.b = charset;
        this.c = new byte[i];
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void c() throws IOException {
        int i = this.a.read(this.c, 0, this.c.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.d = 0;
        this.e = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a() {
        /*
            r7 = this;
            java.io.InputStream r0 = r7.a
            monitor-enter(r0)
            byte[] r1 = r7.c     // Catch: java.lang.Throwable -> L97
            if (r1 != 0) goto Lf
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L97
            java.lang.String r1 = "LineReader is closed"
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L97
            throw r7     // Catch: java.lang.Throwable -> L97
        Lf:
            int r1 = r7.d     // Catch: java.lang.Throwable -> L97
            int r2 = r7.e     // Catch: java.lang.Throwable -> L97
            if (r1 < r2) goto L18
            r7.c()     // Catch: java.lang.Throwable -> L97
        L18:
            int r1 = r7.d     // Catch: java.lang.Throwable -> L97
        L1a:
            int r2 = r7.e     // Catch: java.lang.Throwable -> L97
            r3 = 10
            if (r1 == r2) goto L51
            byte[] r2 = r7.c     // Catch: java.lang.Throwable -> L97
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L97
            if (r2 != r3) goto L4e
            int r2 = r7.d     // Catch: java.lang.Throwable -> L97
            if (r1 == r2) goto L35
            byte[] r2 = r7.c     // Catch: java.lang.Throwable -> L97
            int r3 = r1 + (-1)
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L97
            r4 = 13
            if (r2 != r4) goto L35
            goto L36
        L35:
            r3 = r1
        L36:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L97
            byte[] r4 = r7.c     // Catch: java.lang.Throwable -> L97
            int r5 = r7.d     // Catch: java.lang.Throwable -> L97
            int r6 = r7.d     // Catch: java.lang.Throwable -> L97
            int r3 = r3 - r6
            java.nio.charset.Charset r6 = r7.b     // Catch: java.lang.Throwable -> L97
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L97
            r2.<init>(r4, r5, r3, r6)     // Catch: java.lang.Throwable -> L97
            int r1 = r1 + 1
            r7.d = r1     // Catch: java.lang.Throwable -> L97
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L97
            return r2
        L4e:
            int r1 = r1 + 1
            goto L1a
        L51:
            com.a.a.a.b$1 r1 = new com.a.a.a.b$1     // Catch: java.lang.Throwable -> L97
            int r2 = r7.e     // Catch: java.lang.Throwable -> L97
            int r4 = r7.d     // Catch: java.lang.Throwable -> L97
            int r2 = r2 - r4
            int r2 = r2 + 80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L97
        L5d:
            byte[] r2 = r7.c     // Catch: java.lang.Throwable -> L97
            int r4 = r7.d     // Catch: java.lang.Throwable -> L97
            int r5 = r7.e     // Catch: java.lang.Throwable -> L97
            int r6 = r7.d     // Catch: java.lang.Throwable -> L97
            int r5 = r5 - r6
            r1.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L97
            r2 = -1
            r7.e = r2     // Catch: java.lang.Throwable -> L97
            r7.c()     // Catch: java.lang.Throwable -> L97
            int r2 = r7.d     // Catch: java.lang.Throwable -> L97
        L71:
            int r4 = r7.e     // Catch: java.lang.Throwable -> L97
            if (r2 == r4) goto L5d
            byte[] r4 = r7.c     // Catch: java.lang.Throwable -> L97
            r4 = r4[r2]     // Catch: java.lang.Throwable -> L97
            if (r4 != r3) goto L94
            int r3 = r7.d     // Catch: java.lang.Throwable -> L97
            if (r2 == r3) goto L8a
            byte[] r3 = r7.c     // Catch: java.lang.Throwable -> L97
            int r4 = r7.d     // Catch: java.lang.Throwable -> L97
            int r5 = r7.d     // Catch: java.lang.Throwable -> L97
            int r5 = r2 - r5
            r1.write(r3, r4, r5)     // Catch: java.lang.Throwable -> L97
        L8a:
            int r2 = r2 + 1
            r7.d = r2     // Catch: java.lang.Throwable -> L97
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> L97
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L97
            return r7
        L94:
            int r2 = r2 + 1
            goto L71
        L97:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L97
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.b.a():java.lang.String");
    }

    public boolean b() {
        return this.e == -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.a) {
            if (this.c != null) {
                this.c = null;
                this.a.close();
            }
        }
    }
}
