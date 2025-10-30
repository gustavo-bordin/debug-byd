package br.com.rory.electro.database.migrations;

import android.database.sqlite.SQLiteDatabase;
import br.com.rory.electro.database.c;
import com.rory.electro.p000native.NativeLoader;

/* loaded from: classes.dex */
public class Version2 implements c {
    static {
        NativeLoader.classesInit0(413);
    }

    @Override // br.com.rory.electro.database.c
    public native void onUpgrade(SQLiteDatabase sQLiteDatabase);
}
