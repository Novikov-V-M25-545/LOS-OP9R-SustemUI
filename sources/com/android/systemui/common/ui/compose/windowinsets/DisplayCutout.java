package com.android.systemui.common.ui.compose.windowinsets;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayCutout {
    public final int bottom;
    public final int left;
    public final CutoutLocation location;
    public final int right;
    public final int top;
    public final android.view.DisplayCutout viewDisplayCutoutKeyguardStatusBarView;

    public DisplayCutout(int i, int i2, int i3, int i4, CutoutLocation cutoutLocation, android.view.DisplayCutout displayCutout) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
        this.location = cutoutLocation;
        this.viewDisplayCutoutKeyguardStatusBarView = displayCutout;
        Math.abs(i3 - i);
        Math.abs(i4 - i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayCutout)) {
            return false;
        }
        DisplayCutout displayCutout = (DisplayCutout) obj;
        return this.left == displayCutout.left && this.top == displayCutout.top && this.right == displayCutout.right && this.bottom == displayCutout.bottom && this.location == displayCutout.location && Intrinsics.areEqual(this.viewDisplayCutoutKeyguardStatusBarView, displayCutout.viewDisplayCutoutKeyguardStatusBarView);
    }

    public final int hashCode() {
        int iHashCode = (this.location.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bottom, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.right, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31), 31)) * 31;
        android.view.DisplayCutout displayCutout = this.viewDisplayCutoutKeyguardStatusBarView;
        return iHashCode + (displayCutout == null ? 0 : displayCutout.hashCode());
    }

    public final String toString() {
        android.view.DisplayCutout displayCutout = this.viewDisplayCutoutKeyguardStatusBarView;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.left, this.top, "DisplayCutout(left=", ", top=", ", right=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, this.right, ", bottom=", this.bottom, ", location=");
        sbM.append(this.location);
        sbM.append(", viewDisplayCutoutKeyguardStatusBarView=");
        sbM.append(displayCutout);
        sbM.append(")");
        return sbM.toString();
    }
}
