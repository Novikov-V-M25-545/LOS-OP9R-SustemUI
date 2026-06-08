package com.android.systemui.flags;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlagDependenciesNotifier$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FlagDependenciesBase$Dependency flagDependenciesBase$Dependency = (FlagDependenciesBase$Dependency) obj;
        return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(flagDependenciesBase$Dependency.alphaName, " DEPENDS ON ", flagDependenciesBase$Dependency.betaName);
    }
}
