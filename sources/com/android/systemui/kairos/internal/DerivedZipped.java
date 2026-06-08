package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MutableArrayMapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DerivedZipped extends StateDerived {
    public NameData nameData;
    public MutableArrayMapK.Factory storeFactory;
    public Init upstream;
    public int upstreamSize;

    @Override // com.android.systemui.kairos.internal.StateDerived
    public final Pair recalc(EvalScope evalScope) {
        MutableMapK mutableMapKCreate = this.storeFactory.create(Integer.valueOf(this.upstreamSize));
        long jMax = 0;
        for (Map.Entry entry : (Iterable) this.upstream.connect(evalScope)) {
            Object key = entry.getKey();
            Pair currentWithEpoch = ((StateImpl) entry.getValue()).store.getCurrentWithEpoch(evalScope);
            Object objComponent1 = currentWithEpoch.component1();
            jMax = Math.max(jMax, ((Number) currentWithEpoch.component2()).longValue());
            ((MutableArrayMapK) mutableMapKCreate).put(key, objComponent1);
        }
        return new Pair(mutableMapKCreate, Long.valueOf(jMax));
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedZipped.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
