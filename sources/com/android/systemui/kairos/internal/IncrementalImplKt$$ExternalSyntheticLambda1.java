package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.IncrementalKt$$ExternalSyntheticLambda6;
import com.android.systemui.kairos.internal.store.StoreEntry;
import com.android.systemui.kairos.util.Maybe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IncrementalImplKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ IncrementalKt$$ExternalSyntheticLambda6 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object objM2299boximpl;
        IncrementalKt$$ExternalSyntheticLambda6 incrementalKt$$ExternalSyntheticLambda6 = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        Map map = (Map) obj2;
        ((Integer) obj3).getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Maybe maybe = (Maybe) entry.getValue();
            if (maybe instanceof Maybe.Present) {
                objM2299boximpl = Maybe.Present.m2299boximpl(incrementalKt$$ExternalSyntheticLambda6.invoke(evalScope, new StoreEntry(key2, ((Maybe.Present) maybe).value)));
            } else {
                if (!(maybe instanceof Maybe.Absent)) {
                    throw new NoWhenBranchMatchedException();
                }
                objM2299boximpl = Maybe.Absent.INSTANCE;
            }
            linkedHashMap.put(key, objM2299boximpl);
        }
        return linkedHashMap;
    }
}
