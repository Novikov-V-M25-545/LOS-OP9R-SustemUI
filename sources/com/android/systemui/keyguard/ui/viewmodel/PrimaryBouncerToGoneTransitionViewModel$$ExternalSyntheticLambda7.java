package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ViewStateAccessor f$1;
    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ref$FloatRef ref$FloatRef = this.f$0;
        ViewStateAccessor viewStateAccessor = this.f$1;
        PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = this.f$2;
        ref$FloatRef.element = ((Number) viewStateAccessor.alpha.invoke()).floatValue();
        primaryBouncerToGoneTransitionViewModel.leaveShadeOpen = primaryBouncerToGoneTransitionViewModel.statusBarStateController.mLeaveOpenOnKeyguardHide;
        primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard = primaryBouncerToGoneTransitionViewModel.primaryBouncerInteractor.willRunDismissFromKeyguard();
        return Unit.INSTANCE;
    }
}
