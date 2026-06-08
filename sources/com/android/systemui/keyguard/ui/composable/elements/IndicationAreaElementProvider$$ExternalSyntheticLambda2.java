package com.android.systemui.keyguard.ui.composable.elements;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IndicationAreaElementProvider$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ DisposableHandle f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DisposableHandle disposableHandle = this.f$0;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        return Unit.INSTANCE;
    }
}
