package com.android.systemui.security.data.repository;

import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecurityRepositoryImpl$security$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SecurityRepositoryImpl f$0;
    public /* synthetic */ SecurityController.SecurityControllerCallback f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SecurityRepositoryImpl securityRepositoryImpl = this.f$0;
        ((SecurityControllerImpl) securityRepositoryImpl.securityController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
