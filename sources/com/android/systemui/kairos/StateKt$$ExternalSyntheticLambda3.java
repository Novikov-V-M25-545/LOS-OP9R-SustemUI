package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.NoScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.WithPrev;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StateKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                return (StateImpl) ((State) ((Function2) obj3).invoke(NoScope.INSTANCE, obj2)).getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect((EvalScope) obj);
            case 1:
                return ((Function2) obj3).invoke(NoScope.INSTANCE, obj2);
            case 2:
                return ((Function2) obj3).invoke(NoScope.INSTANCE, obj2);
            default:
                return new WithPrev(((TransactionScope) obj).sample((State) obj3), obj2);
        }
    }
}
