package com.android.systemui.statusbar.notification.collection.listbuilder;

import java.lang.invoke.VarHandle;
import java.util.Comparator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SemiStableSort$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ SemiStableSort f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SemiStableSort semiStableSort = this.f$0;
        SemiStableSort$preallocatedMapToIndexComparator$2$1 semiStableSort$preallocatedMapToIndexComparator$2$1 = new SemiStableSort$preallocatedMapToIndexComparator$2$1();
        semiStableSort$preallocatedMapToIndexComparator$2$1.this$0 = semiStableSort;
        VarHandle.storeStoreFence();
        return Comparator.comparingInt(semiStableSort$preallocatedMapToIndexComparator$2$1);
    }
}
