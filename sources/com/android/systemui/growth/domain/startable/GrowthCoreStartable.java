package com.android.systemui.growth.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.growth.domain.interactor.GrowthInteractor;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GrowthCoreStartable implements CoreStartable {
    public final GrowthInteractor growthInteractor;

    public GrowthCoreStartable(GrowthInteractor growthInteractor, CoroutineScope coroutineScope) {
        this.growthInteractor = growthInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
