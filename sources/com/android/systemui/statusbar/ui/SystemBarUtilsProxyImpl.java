package com.android.systemui.statusbar.ui;

import android.content.Context;
import android.graphics.Insets;
import android.view.DisplayCutout;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemBarUtilsProxyImpl {
    public Context appContext;

    public final int getStatusBarHeaderHeightKeyguard(Context context) {
        Insets waterfallInsets;
        if (context == null) {
            context = this.appContext;
        }
        DisplayCutout cutout = context.getDisplay().getCutout();
        return Math.max(SystemBarUtils.getStatusBarHeight(this.appContext), context.getResources().getDimensionPixelSize(R.dimen.status_bar_header_height_keyguard) + ((cutout == null || (waterfallInsets = cutout.getWaterfallInsets()) == null) ? 0 : waterfallInsets.top));
    }
}
