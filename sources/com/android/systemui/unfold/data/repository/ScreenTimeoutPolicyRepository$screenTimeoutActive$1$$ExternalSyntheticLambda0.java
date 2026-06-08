package com.android.systemui.unfold.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScreenTimeoutPolicyRepository f$0;
    public /* synthetic */ ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository = this.f$0;
        screenTimeoutPolicyRepository.powerManager.removeScreenTimeoutPolicyListener(0, this.f$1);
        return Unit.INSTANCE;
    }
}
