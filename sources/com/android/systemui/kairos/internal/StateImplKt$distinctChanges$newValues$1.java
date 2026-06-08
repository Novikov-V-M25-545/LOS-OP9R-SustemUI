package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateImplKt$distinctChanges$newValues$1 implements Function3 {
    public final /* synthetic */ CachedStateStore $state;

    public StateImplKt$distinctChanges$newValues$1(CachedStateStore cachedStateStore) {
        this.$state = cachedStateStore;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EvalScope evalScope = (EvalScope) obj;
        ((Number) obj3).intValue();
        CachedStateStore cachedStateStore = this.$state;
        if (Intrinsics.areEqual(obj2, cachedStateStore.getCurrentWithEpoch(evalScope).component1())) {
            return Maybe.Absent.INSTANCE;
        }
        cachedStateStore.setCacheFromPush(evalScope.getEpoch(), obj2);
        return Maybe.Present.m2299boximpl(obj2);
    }
}
