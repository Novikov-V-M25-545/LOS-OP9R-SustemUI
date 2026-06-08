package com.android.systemui.shade.display;

import com.android.systemui.CoreStartable;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import dagger.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PendingDisplayChangeController implements CoreStartable {
    public final CoroutineScope mainScope;
    public final Lazy notificationShadeWindowController;
    public final kotlin.Lazy onPendingScreenTurningOn$delegate = LazyKt__LazyJVMKt.lazy(new PendingDisplayChangeController$$ExternalSyntheticLambda0());
    public final PowerInteractor powerInteractor;

    public PendingDisplayChangeController(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, Lazy lazy, PowerInteractor powerInteractor) {
        this.mainScope = coroutineScope2;
        this.notificationShadeWindowController = lazy;
        this.powerInteractor = powerInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
