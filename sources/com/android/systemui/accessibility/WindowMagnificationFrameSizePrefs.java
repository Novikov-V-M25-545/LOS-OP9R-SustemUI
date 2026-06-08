package com.android.systemui.accessibility;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Size;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowMagnificationFrameSizePrefs {
    public Context mContext;
    public SharedPreferences mWindowMagnificationSizePreferences;

    public final String getKey() {
        return String.valueOf(this.mContext.getResources().getConfiguration().smallestScreenWidthDp);
    }

    public final void saveIndexAndSizeForCurrentDensity(int i, Size size) {
        this.mWindowMagnificationSizePreferences.edit().putString(getKey(), i + "," + size).apply();
    }
}
