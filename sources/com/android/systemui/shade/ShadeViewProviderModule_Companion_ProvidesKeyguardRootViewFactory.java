package com.android.systemui.shade;

import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesKeyguardRootViewFactory implements Provider {
    public static KeyguardRootView providesKeyguardRootView(NotificationShadeWindowView notificationShadeWindowView) {
        KeyguardRootView keyguardRootView = (KeyguardRootView) notificationShadeWindowView.requireViewById(R.id.keyguard_root_view);
        keyguardRootView.getClass();
        return keyguardRootView;
    }
}
