package com.android.systemui.flags;

import com.android.systemui.Dependency;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RefactorFlag$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ RefactorFlag f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RefactorFlag refactorFlag = this.f$0;
        FeatureFlags featureFlags = (FeatureFlags) Dependency.sDependency.getDependencyInner(FeatureFlags.class);
        Function1 function1 = refactorFlag.readFlagValue;
        featureFlags.getClass();
        Boolean bool = (Boolean) function1.invoke(featureFlags);
        bool.getClass();
        return bool;
    }
}
