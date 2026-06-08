package com.android.systemui.log.table;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DiffableExtensionsKairosKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ Ref$BooleanRef f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TableLogBuffer tableLogBuffer = this.f$0;
        Ref$BooleanRef ref$BooleanRef = this.f$3;
        ((TableLogBufferImpl) tableLogBuffer).logChange("", "operatorName", (String) obj2, ref$BooleanRef.element);
        ref$BooleanRef.element = false;
        return Unit.INSTANCE;
    }
}
