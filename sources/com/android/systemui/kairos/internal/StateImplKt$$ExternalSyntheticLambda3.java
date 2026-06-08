package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.StateKt$$ExternalSyntheticLambda3;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda3 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        switch (i) {
            case 0:
                ((Integer) obj3).intValue();
                return function2.invoke((EvalScope) obj, obj2);
            default:
                ((Integer) obj3).getClass();
                return ((StateKt$$ExternalSyntheticLambda3) function2).invoke((EvalScope) obj, obj2);
        }
    }
}
