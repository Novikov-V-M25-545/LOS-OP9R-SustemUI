package com.android.wm.shell.compatui.letterbox;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxConfiguration {
    public final Context context;
    public int letterboxActivityCornersRadius;
    public final int letterboxActivityDefaultCornersRadius;
    public Color letterboxBackgroundColorOverride;
    public Integer letterboxBackgroundColorResourceIdOverride;

    public LetterboxConfiguration(Context context) {
        this.context = context;
        int integer = context.getResources().getInteger(R.integer.config_lowBatteryCloseWarningBump);
        this.letterboxActivityDefaultCornersRadius = integer;
        this.letterboxActivityCornersRadius = integer;
    }

    public final Color getLetterboxBackgroundColor() {
        Color color = this.letterboxBackgroundColorOverride;
        if (color != null) {
            color.getClass();
            return color;
        }
        Integer numValueOf = this.letterboxBackgroundColorResourceIdOverride;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(R.color.control_default_material);
        }
        Resources resources = this.context.getResources();
        numValueOf.getClass();
        return Color.valueOf(resources.getColor(numValueOf.intValue(), null));
    }
}
