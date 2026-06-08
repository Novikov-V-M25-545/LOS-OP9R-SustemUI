package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ AlternateBouncerToGoneTransitionViewModel f$1;
    public /* synthetic */ Ref$FloatRef f$2;
    public /* synthetic */ ViewStateAccessor f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel = this.f$1;
        Ref$FloatRef ref$FloatRef = this.f$2;
        ViewStateAccessor viewStateAccessor = this.f$3;
        ref$BooleanRef.element = alternateBouncerToGoneTransitionViewModel.statusBarStateController.mLeaveOpenOnKeyguardHide;
        ref$FloatRef.element = ((Number) viewStateAccessor.alpha.invoke()).floatValue();
        return Unit.INSTANCE;
    }
}
