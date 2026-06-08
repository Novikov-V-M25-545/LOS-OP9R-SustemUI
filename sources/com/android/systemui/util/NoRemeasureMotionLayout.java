package com.android.systemui.util;

import android.content.Context;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.Choreographer;
import androidx.constraintlayout.motion.widget.MotionLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoRemeasureMotionLayout extends MotionLayout {
    public Long lastFrame;
    public Integer lastHeightSpec;
    public Integer lastWidthSpec;

    public NoRemeasureMotionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num;
        Integer num2 = this.lastWidthSpec;
        if (num2 != null && num2.intValue() == i && (num = this.lastHeightSpec) != null && num.intValue() == i2) {
            Choreographer mainThreadInstance = Choreographer.getMainThreadInstance();
            if (Intrinsics.areEqual(mainThreadInstance != null ? Long.valueOf(mainThreadInstance.getFrameTime()) : null, this.lastFrame)) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
        }
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "NoRemeasureMotionLayout - measure");
        }
        try {
            super.onMeasure(i, i2);
            this.lastWidthSpec = Integer.valueOf(i);
            this.lastHeightSpec = Integer.valueOf(i2);
            Choreographer mainThreadInstance2 = Choreographer.getMainThreadInstance();
            this.lastFrame = mainThreadInstance2 != null ? Long.valueOf(mainThreadInstance2.getFrameTime()) : null;
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public /* synthetic */ NoRemeasureMotionLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public NoRemeasureMotionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
