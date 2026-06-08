package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ KeyguardRepositoryImpl f$0;
    public /* synthetic */ KeyguardRepositoryImpl$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyguardRepositoryImpl keyguardRepositoryImpl = this.f$0;
        ((KeyguardStateControllerImpl) keyguardRepositoryImpl.keyguardStateController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
