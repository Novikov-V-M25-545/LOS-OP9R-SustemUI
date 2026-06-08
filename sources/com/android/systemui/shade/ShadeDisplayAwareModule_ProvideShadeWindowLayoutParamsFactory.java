package com.android.systemui.shade;

import android.content.Context;
import android.os.Binder;
import android.view.WindowManager;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeWindowLayoutParamsFactory implements Provider {
    public static WindowManager.LayoutParams provideShadeWindowLayoutParams(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2040, -2147221432, -3);
        layoutParams.token = new Binder();
        layoutParams.gravity = 48;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle("NotificationShade");
        layoutParams.packageName = context.getPackageName();
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.privateFlags |= 512;
        return layoutParams;
    }
}
