package com.android.systemui.log.table;

import com.android.systemui.kairos.DeferredValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DiffableExtensionsKairosKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ DeferredValue f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((Diffable) this.f$0.unwrapped.getValue()).logFull((TableRowLogger) obj);
        return Unit.INSTANCE;
    }
}
