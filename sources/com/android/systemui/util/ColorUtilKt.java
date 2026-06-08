package com.android.systemui.util;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ColorUtilKt {
    public static final int getColorWithAlpha(float f, int i) {
        return Color.argb((int) (f * 255), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final String hexColorString(Integer num) {
        return num != null ? String.format("#%08x", Arrays.copyOf(new Object[]{Integer.valueOf(num.intValue())}, 1)) : "null";
    }
}
