package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.util.Maybe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MergeKt$$ExternalSyntheticLambda1 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object objM2299boximpl;
        EvalScope evalScope = (EvalScope) obj;
        Map map = (Map) obj2;
        ((Integer) obj3).getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Maybe maybe = (Maybe) entry.getValue();
            if (maybe instanceof Maybe.Present) {
                objM2299boximpl = Maybe.Present.m2299boximpl((EventsImpl) EventsKt.getInit((Events) ((Maybe.Present) maybe).value).connect(evalScope));
            } else {
                if (!(maybe instanceof Maybe.Absent)) {
                    throw new NoWhenBranchMatchedException();
                }
                objM2299boximpl = Maybe.Absent.INSTANCE;
            }
            linkedHashMap.put(key, objM2299boximpl);
        }
        return linkedHashMap.entrySet();
    }
}
