package com.android.systemui.customization.clocks;

import android.view.animation.Interpolator;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontTextStyle {
    public final Float fontSizeScale;
    public final Float lineHeight;
    public final long transitionDuration;
    public final Interpolator transitionInterpolator;

    public FontTextStyle(Interpolator interpolator, int i) {
        Float fValueOf = Float.valueOf(147.25f);
        Float fValueOf2 = Float.valueOf(0.98f);
        fValueOf = (i & 1) != 0 ? null : fValueOf;
        fValueOf2 = (i & 2) != 0 ? null : fValueOf2;
        long j = (i & 4) != 0 ? 300L : 800L;
        interpolator = (i & 8) != 0 ? null : interpolator;
        this.lineHeight = fValueOf;
        this.fontSizeScale = fValueOf2;
        this.transitionDuration = j;
        this.transitionInterpolator = interpolator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FontTextStyle)) {
            return false;
        }
        FontTextStyle fontTextStyle = (FontTextStyle) obj;
        return Intrinsics.areEqual(this.lineHeight, fontTextStyle.lineHeight) && Intrinsics.areEqual(this.fontSizeScale, fontTextStyle.fontSizeScale) && this.transitionDuration == fontTextStyle.transitionDuration && Intrinsics.areEqual(this.transitionInterpolator, fontTextStyle.transitionInterpolator);
    }

    public final int hashCode() {
        Float f = this.lineHeight;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.fontSizeScale;
        int iM = Scale$$ExternalSyntheticOutline0.m((iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31, 31, this.transitionDuration);
        Interpolator interpolator = this.transitionInterpolator;
        return iM + (interpolator != null ? interpolator.hashCode() : 0);
    }

    public final String toString() {
        return "FontTextStyle(lineHeight=" + this.lineHeight + ", fontSizeScale=" + this.fontSizeScale + ", transitionDuration=" + this.transitionDuration + ", transitionInterpolator=" + this.transitionInterpolator + ")";
    }
}
