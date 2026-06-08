package com.android.systemui.keyguard.ui;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Ref$BooleanRef f$1;

    public /* synthetic */ KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(((Number) ((Function1) this.f$0).invoke(Boolean.valueOf(this.f$1.element))).floatValue());
            case 1:
                return Float.valueOf(((Number) ((Function1) this.f$0).invoke(Boolean.valueOf(this.f$1.element))).floatValue());
            default:
                this.f$1.element = ((Boolean) ((ShadeInteractorImpl) ((ShadeInteractor) ((KeyguardTransitionAnimationFlow) this.f$0).shadeInteractor.get())).isAnyFullyExpanded.$$delegate_0.getValue()).booleanValue();
                return Unit.INSTANCE;
        }
    }
}
