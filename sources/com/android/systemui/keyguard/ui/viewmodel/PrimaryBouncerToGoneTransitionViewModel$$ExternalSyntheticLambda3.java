package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = this.f$0;
        primaryBouncerToGoneTransitionViewModel.leaveShadeOpen = primaryBouncerToGoneTransitionViewModel.statusBarStateController.mLeaveOpenOnKeyguardHide;
        return Unit.INSTANCE;
    }
}
