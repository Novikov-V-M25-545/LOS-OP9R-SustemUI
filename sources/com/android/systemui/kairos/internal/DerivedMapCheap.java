package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DerivedMapCheap extends StateStore {
    public final NameData nameData;
    public final Function2 transform;
    public final Init upstream;

    public DerivedMapCheap(NameData nameData, Init init, Function2 function2) {
        this.nameData = nameData;
        this.upstream = init;
        this.transform = function2;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.StateStore
    public final Pair getCurrentWithEpoch(EvalScope evalScope) {
        Pair currentWithEpoch = ((StateImpl) this.upstream.connect(evalScope)).store.getCurrentWithEpoch(evalScope);
        return new Pair(this.transform.invoke(evalScope, currentWithEpoch.component1()), Long.valueOf(((Number) currentWithEpoch.component2()).longValue()));
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedMapCheap.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
