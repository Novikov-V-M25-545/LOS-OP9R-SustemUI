package com.android.systemui.globalactions;

import android.animation.ValueAnimator;
import android.view.Window;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLite f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Window f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ int f$4;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        GlobalActionsDialogLite.ActionsDialogLite actionsDialogLite = this.f$0;
        boolean z = this.f$1;
        Window window = this.f$2;
        float f = this.f$3;
        int i = this.f$4;
        int i2 = GlobalActionsDialogLite.ActionsDialogLite.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = z ? fFloatValue : 1.0f - fFloatValue;
        actionsDialogLite.mGlobalActionsLayout.setAlpha(f2);
        window.setDimAmount(actionsDialogLite.mWindowDimAmount * f2);
        float f3 = z ? (1.0f - fFloatValue) * f : f * fFloatValue;
        if (i == 0) {
            actionsDialogLite.mGlobalActionsLayout.setTranslationX(f3);
            return;
        }
        if (i == 1) {
            actionsDialogLite.mGlobalActionsLayout.setTranslationY(-f3);
        } else if (i == 2) {
            actionsDialogLite.mGlobalActionsLayout.setTranslationX(-f3);
        } else {
            if (i != 3) {
                return;
            }
            actionsDialogLite.mGlobalActionsLayout.setTranslationY(f3);
        }
    }
}
