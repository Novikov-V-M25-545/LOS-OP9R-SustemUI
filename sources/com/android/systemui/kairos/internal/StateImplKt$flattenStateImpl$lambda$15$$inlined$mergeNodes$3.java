package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.These;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateImplKt$flattenStateImpl$lambda$15$$inlined$mergeNodes$3 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        These these = (These) obj2;
        ((Number) obj3).intValue();
        if (these instanceof These.First) {
            return ((These.First) these).value;
        }
        if (these instanceof These.Second) {
            return ((These.Second) these).value;
        }
        if (these instanceof These.Both) {
            return ((These.Both) these).second;
        }
        throw new NoWhenBranchMatchedException();
    }
}
