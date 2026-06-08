package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((Ref$FloatRef) this.f$0).element = ((Number) ((ViewStateAccessor) this.f$1).alpha.invoke()).floatValue();
                break;
            default:
                AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel = (AodToLockscreenTransitionViewModel) this.f$0;
                ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) ((ShadeInteractor) this.f$1);
                aodToLockscreenTransitionViewModel.isShadeExpanded = ((Number) shadeInteractorImpl.baseShadeInteractor.getShadeExpansion().getValue()).floatValue() > 0.0f || ((Number) shadeInteractorImpl.baseShadeInteractor.getQsExpansion().getValue()).floatValue() > 0.0f;
                break;
        }
        return Unit.INSTANCE;
    }
}
