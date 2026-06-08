package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel f$0;
    public /* synthetic */ Function0 f$1;

    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = this.f$0;
                Function0 function0 = this.f$1;
                primaryBouncerToGoneTransitionViewModel.leaveShadeOpen = primaryBouncerToGoneTransitionViewModel.statusBarStateController.mLeaveOpenOnKeyguardHide;
                primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard = ((Boolean) function0.invoke()).booleanValue();
                break;
            default:
                this.f$0.willRunDismissFromKeyguard = ((Boolean) this.f$1.invoke()).booleanValue();
                break;
        }
        return Unit.INSTANCE;
    }
}
