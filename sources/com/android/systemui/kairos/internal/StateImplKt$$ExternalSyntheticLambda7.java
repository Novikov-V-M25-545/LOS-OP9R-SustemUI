package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MutableMapK;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda7 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StateImplKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EvalScope evalScope = (EvalScope) obj;
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj3).intValue();
                return CollectionsKt.toList(((MutableMapK) obj2).values());
            default:
                ((Integer) obj3).intValue();
                return ((StateImpl) obj2).store.getCurrentWithEpoch(evalScope).getFirst();
        }
    }
}
