package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda11;
import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda3;
import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda9;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function function = this.f$0;
        switch (i) {
            case 0:
                List list = (List) obj2;
                return ((CombineKt$$ExternalSyntheticLambda3) function).invoke((EvalScope) obj, list.get(0), list.get(1), list.get(2));
            case 1:
                List list2 = (List) obj2;
                return ((CombineKt$$ExternalSyntheticLambda9) function).invoke((EvalScope) obj, list2.get(0), list2.get(1), list2.get(2), list2.get(3));
            case 2:
                List list3 = (List) obj2;
                return ((CombineKt$$ExternalSyntheticLambda11) function).invoke((EvalScope) obj, list3.get(0), list3.get(1), list3.get(2), list3.get(3), list3.get(4));
            default:
                List list4 = (List) obj2;
                return ((CombineKt$$ExternalSyntheticLambda4) function).invoke((EvalScope) obj, list4.get(0), list4.get(1));
        }
    }
}
