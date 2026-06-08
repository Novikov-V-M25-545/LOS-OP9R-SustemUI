package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.util.Log;
import com.android.systemui.plugins.PluginProtector;
import com.android.systemui.plugins.ProtectedPluginListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BaseLockscreenElementProtector {
    private static final String CLASS = "BaseLockscreenElement";
    private static final String TAG = "BaseLockscreenElementProtector";

    private BaseLockscreenElementProtector() {
    }

    public static BaseLockscreenElement protect(BaseLockscreenElement baseLockscreenElement, ProtectedPluginListener protectedPluginListener) {
        BaseLockscreenElement baseLockscreenElement2 = (BaseLockscreenElement) PluginProtector.tryProtect(baseLockscreenElement, protectedPluginListener);
        if (baseLockscreenElement2 != null) {
            return baseLockscreenElement2;
        }
        Log.wtf(TAG, "Failed to protect: " + baseLockscreenElement);
        return baseLockscreenElement;
    }
}
