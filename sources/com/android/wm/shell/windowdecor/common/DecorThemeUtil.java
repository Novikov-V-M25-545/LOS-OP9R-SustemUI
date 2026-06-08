package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Color;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DecorThemeUtil {
    public final Context context;
    public final ColorScheme darkColors;
    public final ColorScheme lightColors;

    public DecorThemeUtil(Context context) {
        this.context = context;
        this.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
        this.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
    }

    public final Theme getAppTheme(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription == null) {
            return (this.context.getResources().getConfiguration().uiMode & 48) == 32 ? Theme.DARK : Theme.LIGHT;
        }
        int backgroundColor = taskDescription.getBackgroundColor();
        return backgroundColor == 0 ? (this.context.getResources().getConfiguration().uiMode & 48) == 32 ? Theme.DARK : Theme.LIGHT : ((double) Color.valueOf(backgroundColor).luminance()) < 0.5d ? Theme.DARK : Theme.LIGHT;
    }

    public final ColorScheme getColorScheme(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int iOrdinal = getAppTheme(runningTaskInfo).ordinal();
        if (iOrdinal == 0) {
            return this.lightColors;
        }
        if (iOrdinal == 1) {
            return this.darkColors;
        }
        throw new NoWhenBranchMatchedException();
    }
}
