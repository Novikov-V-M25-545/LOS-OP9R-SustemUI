package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.util.Maybe;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FilterKt$filter$$inlined$filterImpl$1 implements Function3 {
    public /* synthetic */ Function2 $predicate$inlined;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        return ((Boolean) this.$predicate$inlined.invoke((EvalScope) obj, obj2)).booleanValue() ? Maybe.Present.m2299boximpl(obj2) : Maybe.Absent.INSTANCE;
    }
}
