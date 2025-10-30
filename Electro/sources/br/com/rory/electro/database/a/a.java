package br.com.rory.electro.database.a;

import android.database.sqlite.SQLiteDatabase;
import com.rory.electro.p000native.NativeLoader;
import java.util.List;

/* loaded from: classes.dex */
public class a {
    private SQLiteDatabase a;

    static {
        NativeLoader.classesInit0(401);
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    private native String a();

    private native String[] b();

    public native long a(br.com.rory.electro.database.b.a aVar);

    public native List<br.com.rory.electro.database.b.a> a(long j);
}
