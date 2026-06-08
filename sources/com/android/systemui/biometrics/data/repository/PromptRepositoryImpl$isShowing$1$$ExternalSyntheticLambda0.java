package com.android.systemui.biometrics.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PromptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PromptRepositoryImpl f$0;
    public /* synthetic */ PromptRepositoryImpl$isShowing$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PromptRepositoryImpl promptRepositoryImpl = this.f$0;
        promptRepositoryImpl.authController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
