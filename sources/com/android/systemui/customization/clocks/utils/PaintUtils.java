package com.android.systemui.customization.clocks.utils;

import android.graphics.Paint;
import android.graphics.Rect;
import com.android.systemui.plugins.keyguard.VRectF;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PaintUtils {
    public static final Rect tempRect = new Rect();

    /* JADX INFO: renamed from: getTextBounds-iONtfk4, reason: not valid java name */
    public static long m965getTextBoundsiONtfk4(Paint paint, CharSequence charSequence) {
        int length = charSequence.length();
        Rect rect = tempRect;
        paint.getTextBounds(charSequence, 0, length, rect);
        return VRectF.m2483constructorimpl(rect);
    }
}
