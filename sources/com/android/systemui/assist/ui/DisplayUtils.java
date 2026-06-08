package com.android.systemui.assist.ui;

import android.content.Context;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DisplayUtils {
    public static int getCornerRadiusBottom(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size_bottom);
        return dimensionPixelSize == 0 ? context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size) : dimensionPixelSize;
    }

    public static int getCornerRadiusTop(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size_top);
        return dimensionPixelSize == 0 ? context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size) : dimensionPixelSize;
    }
}
