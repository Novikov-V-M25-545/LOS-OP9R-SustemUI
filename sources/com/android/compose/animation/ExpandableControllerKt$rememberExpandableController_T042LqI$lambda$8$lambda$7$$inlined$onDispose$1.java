package com.android.compose.animation;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableControllerKt$rememberExpandableController_T042LqI$lambda$8$lambda$7$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ExpandableControllerImpl $controller$inlined;
    public /* synthetic */ MutableState $isComposed$delegate$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$isComposed$delegate$inlined.setValue(Boolean.FALSE);
        ExpandableControllerImpl expandableControllerImpl = this.$controller$inlined;
        ExpandableControllerImpl$activityController$1 expandableControllerImpl$activityController$1 = expandableControllerImpl.activityControllerForDisposal;
        expandableControllerImpl.activityControllerForDisposal = null;
    }
}
