package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.StoreEntry;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return PullNodesKt.neverImpl;
            default:
                Map.Entry entry = (Map.Entry) obj;
                return new StoreEntry(entry.getKey(), ((StateImpl) entry.getValue()).changes);
        }
    }
}
