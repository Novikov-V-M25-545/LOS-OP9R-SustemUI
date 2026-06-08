package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRootKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DisposableHandle disposableHandle = (DisposableHandle) this.f$0.element;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        return Unit.INSTANCE;
    }
}
