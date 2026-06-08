package com.android.systemui.supervision.data.repository;

import android.app.supervision.SupervisionManager;
import com.android.systemui.supervision.data.repository.SupervisionRepositoryImpl$supervision$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SupervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SupervisionManager f$0;
    public /* synthetic */ SupervisionRepositoryImpl$supervision$1.AnonymousClass1.SupervisionStateListener f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterSupervisionListener(this.f$1);
        return Unit.INSTANCE;
    }
}
