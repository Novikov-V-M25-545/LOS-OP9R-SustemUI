package com.android.compose.animation;

import android.view.ViewGroupOverlay;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ExpandableControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ExpandableControllerImpl expandableControllerImpl = this.f$0;
        return Boolean.valueOf((((TransitionAnimator.State) expandableControllerImpl.animatorState$delegate.getValue()) == null || ((ViewGroupOverlay) expandableControllerImpl.overlay$delegate.getValue()) == null) ? false : true);
    }
}
