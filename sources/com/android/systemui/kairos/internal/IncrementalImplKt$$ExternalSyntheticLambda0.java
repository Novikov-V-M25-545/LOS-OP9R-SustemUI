package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.IncrementalKt$$ExternalSyntheticLambda6;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IncrementalImplKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ IncrementalKt$$ExternalSyntheticLambda6 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        IncrementalKt$$ExternalSyntheticLambda6 incrementalKt$$ExternalSyntheticLambda6 = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        Map map = (Map) obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), incrementalKt$$ExternalSyntheticLambda6.invoke(evalScope, entry));
        }
        return linkedHashMap;
    }
}
