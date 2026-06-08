package com.android.systemui.flags;

import com.android.systemui.flags.ConditionalRestarter;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NotOccludedCondition implements ConditionalRestarter.Condition {
    public Lazy keyguardTransitionInteractorLazy;

    @Override // com.android.systemui.flags.ConditionalRestarter.Condition
    public final Flow getCanRestartNow() {
        MutableSharedFlow transitionValueFlow = ((KeyguardTransitionInteractor) this.keyguardTransitionInteractorLazy.get()).getTransitionValueFlow(KeyguardState.OCCLUDED);
        NotOccludedCondition$special$$inlined$map$2 notOccludedCondition$special$$inlined$map$2 = new NotOccludedCondition$special$$inlined$map$2();
        notOccludedCondition$special$$inlined$map$2.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        return notOccludedCondition$special$$inlined$map$2;
    }
}
