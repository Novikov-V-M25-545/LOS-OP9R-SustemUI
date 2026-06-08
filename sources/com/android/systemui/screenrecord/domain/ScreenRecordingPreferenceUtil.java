package com.android.systemui.screenrecord.domain;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingPreferenceUtil {
    public final Context context;

    public ScreenRecordingPreferenceUtil(Context context) {
        this.context = context;
    }

    public final void restoreShowTapsSetting() {
        Settings.System.putInt(this.context.getContentResolver(), "show_touches", this.context.getSharedPreferences("com.android.systemui.screenrecord", 0).getBoolean("stored_show_taps_value", false) ? 1 : 0);
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences("com.android.systemui.screenrecord", 0).edit();
        editorEdit.putBoolean("update_show_taps", false);
        editorEdit.apply();
    }

    public final void updateShowTaps(boolean z) {
        boolean z2 = Settings.System.getInt(this.context.getContentResolver(), "show_touches", 0) != 0;
        Settings.System.putInt(this.context.getContentResolver(), "show_touches", z ? 1 : 0);
        if (z != z2) {
            SharedPreferences.Editor editorEdit = this.context.getSharedPreferences("com.android.systemui.screenrecord", 0).edit();
            editorEdit.putBoolean("stored_show_taps_value", z2);
            editorEdit.putBoolean("update_show_taps", true);
            editorEdit.apply();
        }
    }
}
