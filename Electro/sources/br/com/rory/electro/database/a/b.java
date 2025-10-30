package br.com.rory.electro.database.a;

import android.database.sqlite.SQLiteDatabase;
import com.rory.electro.p000native.NativeLoader;

/* loaded from: classes.dex */
public class b {
    private SQLiteDatabase a;

    static {
        NativeLoader.classesInit0(400);
    }

    public b(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    private native String b();

    private native String[] c();

    public native br.com.rory.electro.database.b.b a();

    public native void a(br.com.rory.electro.database.b.b bVar);
}
