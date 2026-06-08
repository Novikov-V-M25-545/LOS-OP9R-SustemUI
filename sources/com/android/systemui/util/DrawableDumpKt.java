package com.android.systemui.util;

import android.content.res.ColorStateList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DrawableDumpKt {
    public static final void appendColors(Appendable appendable, ColorStateList colorStateList) {
        int[] colors = colorStateList.getColors();
        if (colors.length == 1) {
            ((StringBuilder) appendable).append((CharSequence) ColorUtilKt.hexColorString(Integer.valueOf(colors[0])));
            return;
        }
        StringBuilder sb = (StringBuilder) appendable;
        sb.append((CharSequence) "<ColorStateList size=");
        sb.append((CharSequence) String.valueOf(colors.length));
        sb.append((CharSequence) " default=");
        sb.append((CharSequence) ColorUtilKt.hexColorString(Integer.valueOf(colorStateList.getDefaultColor())));
        sb.append((CharSequence) ">");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.StringBuilder appendDrawable(java.lang.StringBuilder r12, android.graphics.drawable.Drawable r13) {
        /*
            Method dump skipped, instruction units count: 697
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.DrawableDumpKt.appendDrawable(java.lang.StringBuilder, android.graphics.drawable.Drawable):java.lang.StringBuilder");
    }
}
