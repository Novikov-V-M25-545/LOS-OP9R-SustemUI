package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.util.kotlin.Quint;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Quint quint = (Quint) obj;
        return Boolean.valueOf(!((Boolean) quint.first).booleanValue() && ((Boolean) quint.second).booleanValue());
    }
}
