package com.android.systemui.kairos;

import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SelectorKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return MapsKt.mapOf(new Pair(obj2, Boolean.TRUE), new Pair(((TransactionScope) obj).sampleDeferred(this.f$0).unwrapped.getValue(), Boolean.FALSE));
    }
}
