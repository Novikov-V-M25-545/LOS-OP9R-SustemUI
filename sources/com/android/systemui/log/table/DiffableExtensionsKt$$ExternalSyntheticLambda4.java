package com.android.systemui.log.table;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DiffableExtensionsKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Diffable f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TableLogBuffer tableLogBuffer = this.f$0;
        String str = this.f$1;
        Diffable diffable = this.f$2;
        DiffableExtensionsKt$$ExternalSyntheticLambda6 diffableExtensionsKt$$ExternalSyntheticLambda6 = new DiffableExtensionsKt$$ExternalSyntheticLambda6();
        diffableExtensionsKt$$ExternalSyntheticLambda6.f$0 = diffable;
        VarHandle.storeStoreFence();
        ((TableLogBufferImpl) tableLogBuffer).logChange(str, true, diffableExtensionsKt$$ExternalSyntheticLambda6);
        return diffable;
    }
}
