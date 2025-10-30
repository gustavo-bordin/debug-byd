package br.com.rory.electro.activity.main;

import android.os.Bundle;
import android.support.design.R;
import android.support.v4.view.InputDeviceCompat;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import com.rory.electro.p000native.NativeLoader;

/* loaded from: classes.dex */
public class SettingsActivity extends AppCompatActivity {

    /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        static {
            NativeLoader.classesInit0(261);
        }

        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ Button a;

        /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$2$1$1, reason: invalid class name and collision with other inner class name */
            class RunnableC00041 implements Runnable {
                static {
                    NativeLoader.classesInit0(103);
                }

                RunnableC00041() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$2$1$2, reason: invalid class name and collision with other inner class name */
            class RunnableC00052 implements Runnable {
                static {
                    NativeLoader.classesInit0(104);
                }

                RunnableC00052() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$2$1$3, reason: invalid class name */
            class AnonymousClass3 implements Runnable {
                static {
                    NativeLoader.classesInit0(R.styleable.AppCompatTheme_windowActionBar);
                }

                AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$2$1$4, reason: invalid class name */
            class AnonymousClass4 implements Runnable {
                static {
                    NativeLoader.classesInit0(101);
                }

                AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            static {
                NativeLoader.classesInit0(277);
            }

            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public native void run();
        }

        static {
            NativeLoader.classesInit0(260);
        }

        AnonymousClass2(Button button) {
            this.a = button;
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ Button a;

        /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$3$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$3$1$1, reason: invalid class name and collision with other inner class name */
            class RunnableC00061 implements Runnable {
                static {
                    NativeLoader.classesInit0(51);
                }

                RunnableC00061() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$3$1$2, reason: invalid class name */
            class AnonymousClass2 implements Runnable {
                static {
                    NativeLoader.classesInit0(48);
                }

                AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$3$1$3, reason: invalid class name and collision with other inner class name */
            class RunnableC00073 implements Runnable {
                static {
                    NativeLoader.classesInit0(56);
                }

                RunnableC00073() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$3$1$4, reason: invalid class name */
            class AnonymousClass4 implements Runnable {
                static {
                    NativeLoader.classesInit0(55);
                }

                AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public native void run();
            }

            static {
                NativeLoader.classesInit0(254);
            }

            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public native void run();
        }

        static {
            NativeLoader.classesInit0(259);
        }

        AnonymousClass3(Button button) {
            this.a = button;
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        static {
            NativeLoader.classesInit0(InputDeviceCompat.SOURCE_KEYBOARD);
        }

        AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: br.com.rory.electro.activity.main.SettingsActivity$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        static {
            NativeLoader.classesInit0(256);
        }

        AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    static {
        NativeLoader.classesInit0(176);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native String a(boolean z);

    private native void a();

    private native void b();

    private native void c();

    private native void d();

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityGingerbread, android.app.Activity
    public native void onCreate(Bundle bundle);
}
