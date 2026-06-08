package com.android.systemui.flags;

import com.android.systemui.flags.ConditionalRestarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import dagger.Lazy;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenIdleCondition implements ConditionalRestarter.Condition {
    public Lazy powerInteractorLazy;

    @Override // com.android.systemui.flags.ConditionalRestarter.Condition
    public final Flow getCanRestartNow() {
        return ((PowerInteractor) this.powerInteractorLazy.get()).isAsleep;
    }
}
