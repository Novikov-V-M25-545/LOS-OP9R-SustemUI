package com.android.systemui.shade.ui;

import android.R;
import android.content.Context;
import com.android.internal.graphics.ColorUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeColors {
    public static final int shadePanel(Context context, boolean z, boolean z2) {
        return z ? z2 ? ColorUtils.compositeColors(ColorUtils.compositeColors(context.getResources().getColor(R.color.surface_effect_2, context.getTheme()), context.getResources().getColor(R.color.surface_effect_1, context.getTheme())), context.getResources().getColor(R.color.surface_effect_3, context.getTheme())) : ColorUtils.compositeColors(context.getResources().getColor(R.color.surface_effect_2, context.getTheme()), context.getResources().getColor(R.color.surface_effect_1, context.getTheme())) : context.getColor(com.android.wm.shell.R.color.shade_panel_fallback);
    }
}
