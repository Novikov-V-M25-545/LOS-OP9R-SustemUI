package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import kotlin.Pair;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DerivedFlatten extends StateDerived {
    public NameData nameData;
    public StateImplKt$$ExternalSyntheticLambda6 upstream;

    @Override // com.android.systemui.kairos.internal.StateDerived
    public final Pair recalc(EvalScope evalScope) {
        Pair currentWithEpoch = ((StateImpl) this.upstream.f$0).store.getCurrentWithEpoch(evalScope);
        StateImpl stateImpl = (StateImpl) currentWithEpoch.component1();
        long jLongValue = ((Number) currentWithEpoch.component2()).longValue();
        Pair currentWithEpoch2 = stateImpl.store.getCurrentWithEpoch(evalScope);
        return new Pair(currentWithEpoch2.component1(), Long.valueOf(Math.max(jLongValue, ((Number) currentWithEpoch2.component2()).longValue())));
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedFlatten.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
