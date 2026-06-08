package com.android.systemui.deviceentry.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.log.TouchHandlingViewLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsAccessibilityOverlayOverlappingTouchHandlingView extends TouchHandlingView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Rect overlappingAccessibilityViewBounds;

    public /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView(Context context, AttributeSet attributeSet, Function0 function0, int i, TouchHandlingViewLogger touchHandlingViewLogger, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, function0, (i2 & 8) != 0 ? ViewConfiguration.getTouchSlop() : i, (i2 & 16) != 0 ? null : touchHandlingViewLogger);
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Rect rect = this.overlappingAccessibilityViewBounds;
        if (rect == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return true;
    }

    public UdfpsAccessibilityOverlayOverlappingTouchHandlingView(Context context, AttributeSet attributeSet, Function0 function0, int i, TouchHandlingViewLogger touchHandlingViewLogger) {
        super(context, attributeSet, function0, i, touchHandlingViewLogger);
    }

    public UdfpsAccessibilityOverlayOverlappingTouchHandlingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, new UdfpsAccessibilityOverlayOverlappingTouchHandlingView$$ExternalSyntheticLambda0(), 0, null, 24, null);
    }
}
