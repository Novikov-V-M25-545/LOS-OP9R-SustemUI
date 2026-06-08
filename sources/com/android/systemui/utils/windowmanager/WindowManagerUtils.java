package com.android.systemui.utils.windowmanager;

import android.content.Context;
import android.view.WindowManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WindowManagerUtils {
    public static final WindowManager getWindowManager(Context context) {
        Object systemService = context.getSystemService((Class<Object>) WindowManager.class);
        systemService.getClass();
        return (WindowManager) systemService;
    }
}
