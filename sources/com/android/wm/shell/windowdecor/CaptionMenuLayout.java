package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CaptionMenuLayout extends FrameLayout {
    public MaximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0 onInterceptHoverListener;

    public CaptionMenuLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        MaximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0 maximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0 = this.onInterceptHoverListener;
        if (maximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0 != null) {
            maximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0.invoke(motionEvent);
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    public CaptionMenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CaptionMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
