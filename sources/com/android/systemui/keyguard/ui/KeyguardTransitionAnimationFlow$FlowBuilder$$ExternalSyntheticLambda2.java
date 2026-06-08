package com.android.systemui.keyguard.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Ref$BooleanRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function2 function2 = this.f$0;
        Ref$BooleanRef ref$BooleanRef = this.f$1;
        Float f = (Float) obj;
        f.floatValue();
        return (Float) function2.invoke(f, Boolean.valueOf(ref$BooleanRef.element));
    }
}
