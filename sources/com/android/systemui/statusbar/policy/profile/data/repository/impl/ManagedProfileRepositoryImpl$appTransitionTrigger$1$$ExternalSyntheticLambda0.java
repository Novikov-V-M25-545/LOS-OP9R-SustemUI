package com.android.systemui.statusbar.policy.profile.data.repository.impl;

import com.android.systemui.statusbar.CommandQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ManagedProfileRepositoryImpl$appTransitionTrigger$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CommandQueue f$0;
    public /* synthetic */ ManagedProfileRepositoryImpl$appTransitionTrigger$1$appTransitionCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeCallback((CommandQueue.Callbacks) this.f$1);
        return Unit.INSTANCE;
    }
}
