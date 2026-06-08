package com.android.systemui.keyguard.data.repository;

import com.android.systemui.log.core.LogLevel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TrustRepositoryImpl$trust$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TrustRepositoryImpl f$0;
    public /* synthetic */ TrustRepositoryImpl$trust$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TrustRepositoryImpl trustRepositoryImpl = this.f$0;
        TrustRepositoryImpl$trust$1$callback$1 trustRepositoryImpl$trust$1$callback$1 = this.f$1;
        trustRepositoryImpl.logger.logBuffer.log("TrustRepositoryLog", LogLevel.VERBOSE, "TrustRepository#unregisterTrustListener", null);
        trustRepositoryImpl.trustManager.unregisterTrustListener(trustRepositoryImpl$trust$1$callback$1);
        return Unit.INSTANCE;
    }
}
