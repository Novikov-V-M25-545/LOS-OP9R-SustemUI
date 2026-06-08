package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DerivedMap extends StateDerived {
    public final NameData nameData;
    public final Function2 transform;
    public final Function1 upstream;

    public DerivedMap(NameData nameData, Function1 function1, Function2 function2) {
        this.nameData = nameData;
        this.upstream = function1;
        this.transform = function2;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.StateDerived
    public final Pair recalc(EvalScope evalScope) {
        Pair currentWithEpoch = ((StateImpl) this.upstream.invoke(evalScope)).store.getCurrentWithEpoch(evalScope);
        Object objComponent1 = currentWithEpoch.component1();
        long jLongValue = ((Number) currentWithEpoch.component2()).longValue();
        if (jLongValue > this.validatedEpoch) {
            return new Pair(this.transform.invoke(evalScope, objComponent1), Long.valueOf(jLongValue));
        }
        return null;
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedMap.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
