package com.android.systemui.shade;

import android.content.Context;
import android.view.WindowManager;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeWindowManagerFactory implements Provider {
    public static WindowManager provideShadeWindowManager(WindowManager windowManager, Context context, WindowManagerProvider windowManagerProvider) {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            ((WindowManagerProviderImpl) windowManagerProvider).getClass();
            windowManager = WindowManagerUtils.getWindowManager(context);
        }
        windowManager.getClass();
        return windowManager;
    }
}
