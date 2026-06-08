package com.android.systemui.statusbar.notification.collection.listbuilder;

import java.util.HashMap;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SemiStableSort$preallocatedMapToIndexComparator$2$1 implements ToIntFunction {
    public /* synthetic */ SemiStableSort this$0;

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        Integer num = (Integer) ((HashMap) this.this$0.preallocatedMapToIndex$delegate.getValue()).get(obj);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
