package com.android.systemui.shade;

import android.content.Context;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LargeScreenHeaderHelper {
    public final Context context;

    public LargeScreenHeaderHelper(Context context) {
        this.context = context;
    }

    public final int getLargeScreenHeaderHeight() {
        Context context = this.context;
        return Math.max(context.getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_height), SystemBarUtils.getStatusBarHeight(context));
    }
}
