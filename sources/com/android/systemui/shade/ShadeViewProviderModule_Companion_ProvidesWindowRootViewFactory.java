package com.android.systemui.shade;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesWindowRootViewFactory implements Provider {
    public static WindowRootView providesWindowRootView(LayoutInflater layoutInflater) {
        WindowRootView windowRootView = (WindowRootView) layoutInflater.inflate(R.layout.super_notification_shade, (ViewGroup) null);
        if (windowRootView != null) {
            return windowRootView;
        }
        throw new IllegalStateException("Window root view could not be properly inflated");
    }
}
