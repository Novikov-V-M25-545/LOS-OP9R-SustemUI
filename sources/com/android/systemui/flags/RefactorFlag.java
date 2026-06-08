package com.android.systemui.flags;

import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RefactorFlag {
    public static final Companion Companion = null;
    public final Object flagName;
    public final Lazy isEnabled$delegate;
    public final Function1 readFlagValue;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    public RefactorFlag(Object obj, Function1 function1) {
        this.flagName = obj;
        this.readFlagValue = function1;
        RefactorFlag$$ExternalSyntheticLambda0 refactorFlag$$ExternalSyntheticLambda0 = new RefactorFlag$$ExternalSyntheticLambda0();
        refactorFlag$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isEnabled$delegate = LazyKt__LazyJVMKt.lazy(refactorFlag$$ExternalSyntheticLambda0);
    }
}
