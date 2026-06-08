package com.android.systemui.kairos;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MergeKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SwitchKt$$ExternalSyntheticLambda1 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SwitchKt$$ExternalSyntheticLambda1 switchKt$$ExternalSyntheticLambda1 = this.f$0;
        Iterator it = ((List) obj2).iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = switchKt$$ExternalSyntheticLambda1.invoke(next, it.next());
        }
        return next;
    }
}
