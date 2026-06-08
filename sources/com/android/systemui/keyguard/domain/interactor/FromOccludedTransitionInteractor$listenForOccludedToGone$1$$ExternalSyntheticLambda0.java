package com.android.systemui.keyguard.domain.interactor;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FromOccludedTransitionInteractor$listenForOccludedToGone$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FromOccludedTransitionInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf((((Boolean) obj).booleanValue() || ((Boolean) this.f$0.keyguardInteractor.isKeyguardShowing.getValue()).booleanValue()) ? false : true);
    }
}
