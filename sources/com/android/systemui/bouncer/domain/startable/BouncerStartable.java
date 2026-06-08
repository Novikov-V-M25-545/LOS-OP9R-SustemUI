package com.android.systemui.bouncer.domain.startable;

import com.android.systemui.CoreStartable;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerStartable implements CoreStartable {
    public final Lazy keyguardMediaKeyInteractor;

    public BouncerStartable(Lazy lazy, CoroutineScope coroutineScope) {
        this.keyguardMediaKeyInteractor = lazy;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
