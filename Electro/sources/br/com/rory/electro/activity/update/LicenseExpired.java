package br.com.rory.electro.activity.update;

import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import br.com.rory.electro.f.c;
import com.rory.electro.p000native.NativeLoader;
import org.greenrobot.eventbus.m;

/* loaded from: classes.dex */
public class LicenseExpired extends AppCompatActivity {
    private TextView a;
    private Button b;
    private ProgressBar c;
    private Handler d;

    /* renamed from: br.com.rory.electro.activity.update.LicenseExpired$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {

        /* renamed from: br.com.rory.electro.activity.update.LicenseExpired$1$1, reason: invalid class name and collision with other inner class name */
        class RunnableC00081 implements Runnable {

            /* renamed from: br.com.rory.electro.activity.update.LicenseExpired$1$1$1, reason: invalid class name and collision with other inner class name */
            class RunnableC00091 implements Runnable {
                static {
                    NativeLoader.classesInit0(416);
                }

                RunnableC00091() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            /* renamed from: br.com.rory.electro.activity.update.LicenseExpired$1$1$2, reason: invalid class name */
            class AnonymousClass2 implements Runnable {
                static {
                    NativeLoader.classesInit0(417);
                }

                AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            static {
                NativeLoader.classesInit0(316);
            }

            RunnableC00081() {
            }

            @Override // java.lang.Runnable
            public native void run();
        }

        static {
            NativeLoader.classesInit0(159);
        }

        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: br.com.rory.electro.activity.update.LicenseExpired$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ c a;

        /* renamed from: br.com.rory.electro.activity.update.LicenseExpired$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            static {
                NativeLoader.classesInit0(294);
            }

            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public native void run();
        }

        static {
            NativeLoader.classesInit0(160);
        }

        AnonymousClass2(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: br.com.rory.electro.activity.update.LicenseExpired$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        static {
            NativeLoader.classesInit0(161);
        }

        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        NativeLoader.classesInit0(282);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void a();

    /* JADX INFO: Access modifiers changed from: private */
    public native void b();

    /* JADX INFO: Access modifiers changed from: private */
    public native void c();

    private native void d();

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityGingerbread, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected native void onDestroy();

    @m
    public native void onPingParsed(c cVar);
}
