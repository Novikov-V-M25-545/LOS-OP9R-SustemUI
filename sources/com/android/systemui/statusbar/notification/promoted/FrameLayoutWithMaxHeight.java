package com.android.systemui.statusbar.notification.promoted;

import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.tracing.Trace;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FrameLayoutWithMaxHeight extends FrameLayout {
    public int maxHeight;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int iMakeMeasureSpec;
        Trace.beginSection("AODPromotedNotif#onMeasure");
        try {
            if (getChildCount() != 1) {
                Log.wtf("AODPromotedNotification", "Should contain exactly one child.");
                super.onMeasure(i, i2);
                return;
            }
            int paddingStart = getPaddingStart() + getPaddingEnd();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode != 0) {
                i3 = this.maxHeight;
                if (i3 > size2) {
                    i3 = size2;
                }
            } else {
                i3 = this.maxHeight;
            }
            View childAt = getChildAt(0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            int i4 = childAt.getLayoutParams().height;
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (i3 > iIntValue) {
                    i3 = iIntValue;
                }
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, ConstraintSet.Layout.UNSET_GONE_MARGIN);
            }
            measureChildWithMargins(childAt, iMakeMeasureSpec2, paddingStart, iMakeMeasureSpec, paddingTop);
            int measuredHeight = childAt.getMeasuredHeight();
            int size3 = View.MeasureSpec.getSize(i);
            if (mode != 0) {
                if (measuredHeight <= size2) {
                    size2 = measuredHeight;
                }
                measuredHeight = size2;
            }
            setMeasuredDimension(size3, measuredHeight);
        } finally {
            android.os.Trace.endSection();
        }
    }
}
