package com.android.systemui.log.table;

import com.android.systemui.kairos.DeferredValue;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DiffableExtensionsKairosKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ DeferredValue f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TableLogBuffer tableLogBuffer = this.f$0;
        String str = this.f$1;
        DeferredValue deferredValue = this.f$2;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda6 diffableExtensionsKairosKt$$ExternalSyntheticLambda6 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda6();
        diffableExtensionsKairosKt$$ExternalSyntheticLambda6.f$0 = deferredValue;
        VarHandle.storeStoreFence();
        ((TableLogBufferImpl) tableLogBuffer).logChange(str, true, diffableExtensionsKairosKt$$ExternalSyntheticLambda6);
        return Unit.INSTANCE;
    }
}
