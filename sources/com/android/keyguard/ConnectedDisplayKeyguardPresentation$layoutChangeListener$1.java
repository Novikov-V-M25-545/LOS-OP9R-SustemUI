package com.android.keyguard;

import android.graphics.Rect;
import android.view.View;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectedDisplayKeyguardPresentation$layoutChangeListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ ConnectedDisplayKeyguardPresentation this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ConnectedDisplayKeyguardPresentation connectedDisplayKeyguardPresentation = this.this$0;
        View view2 = connectedDisplayKeyguardPresentation.clock;
        if (view2 != null) {
            ClockFaceController clockFaceController = connectedDisplayKeyguardPresentation.faceController;
            if (clockFaceController == null) {
                clockFaceController = null;
            }
            clockFaceController.getEvents().onTargetRegionChanged(new Rect(view2.getLeft(), view2.getTop(), view2.getWidth(), view2.getHeight()));
        }
    }
}
