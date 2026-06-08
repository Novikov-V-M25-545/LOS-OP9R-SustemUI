package com.android.systemui.shared.rotation;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda2 implements View.OnHoverListener {
    public /* synthetic */ RotationButtonController f$0;

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        RotationButtonController rotationButtonController = this.f$0;
        rotationButtonController.getClass();
        int actionMasked = motionEvent.getActionMasked();
        rotationButtonController.mHoveringRotationSuggestion = actionMasked == 9 || actionMasked == 7;
        rotationButtonController.rescheduleRotationTimeout(true);
        return false;
    }
}
