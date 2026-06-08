package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IncrementalImplKt$calmUpdates$maybeChanges$1 implements Function3 {
    public final /* synthetic */ CachedStateStore $state;

    public IncrementalImplKt$calmUpdates$maybeChanges$1(CachedStateStore cachedStateStore) {
        this.$state = cachedStateStore;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EvalScope evalScope = (EvalScope) obj;
        ((Number) obj3).intValue();
        CachedStateStore cachedStateStore = this.$state;
        Map map = (Map) cachedStateStore.getCurrentWithEpoch(evalScope).component1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
        IncrementalImplKt$applyPatchCalm$1 incrementalImplKt$applyPatchCalm$1 = new IncrementalImplKt$applyPatchCalm$1();
        incrementalImplKt$applyPatchCalm$1.$current = map;
        incrementalImplKt$applyPatchCalm$1.$filteredPatch = linkedHashMap;
        incrementalImplKt$applyPatchCalm$1.$new = linkedHashMap2;
        VarHandle.storeStoreFence();
        ((Map) obj2).forEach(incrementalImplKt$applyPatchCalm$1);
        Pair pair = null;
        Pair pair2 = !linkedHashMap.isEmpty() ? new Pair(linkedHashMap, linkedHashMap2) : null;
        if (pair2 != null) {
            cachedStateStore.setCacheFromPush(evalScope.getEpoch(), (Map) pair2.component2());
            pair = pair2;
        }
        return pair != null ? Maybe.Present.m2299boximpl(pair) : Maybe.Absent.INSTANCE;
    }
}
