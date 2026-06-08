package com.android.systemui.display.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KioskModeRepositoryImpl f$0;
    public /* synthetic */ KioskModeRepositoryImpl$isInKioskMode$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KioskModeRepositoryImpl kioskModeRepositoryImpl = this.f$0;
        kioskModeRepositoryImpl.taskStackChangeListeners.unregisterTaskStackListener(this.f$1);
        return Unit.INSTANCE;
    }
}
