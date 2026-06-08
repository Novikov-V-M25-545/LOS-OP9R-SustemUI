package com.android.wm.shell.bubbles;

import android.content.Context;
import android.provider.Settings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BubbleDebugConfig {
    public static boolean forceShowUserEducation(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "force_show_bubbles_user_education", 0) != 0;
    }

    public static boolean neverShowUserEducation(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "force_hide_bubbles_user_education", 0) != 0;
    }
}
