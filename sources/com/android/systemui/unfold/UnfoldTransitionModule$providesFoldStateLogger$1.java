package com.android.systemui.unfold;

import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTransitionModule$providesFoldStateLogger$1 implements Function {
    public static final UnfoldTransitionModule$providesFoldStateLogger$1 INSTANCE = new UnfoldTransitionModule$providesFoldStateLogger$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        FoldStateLoggingProviderImpl foldStateLoggingProviderImpl = (FoldStateLoggingProviderImpl) obj;
        foldStateLoggingProviderImpl.getClass();
        FoldStateLogger foldStateLogger = new FoldStateLogger();
        foldStateLogger.foldStateLoggingProvider = foldStateLoggingProviderImpl;
        VarHandle.storeStoreFence();
        return foldStateLogger;
    }
}
