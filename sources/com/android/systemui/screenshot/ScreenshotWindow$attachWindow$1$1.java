package com.android.systemui.screenshot;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotWindow$attachWindow$1$1 implements View.OnApplyWindowInsetsListener {
    public static final ScreenshotWindow$attachWindow$1$1 INSTANCE = new ScreenshotWindow$attachWindow$1$1();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return WindowInsets.CONSUMED;
    }
}
