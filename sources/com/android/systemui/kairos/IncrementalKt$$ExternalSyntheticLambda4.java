package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.NetworkScope;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IncrementalKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Incremental f$0;

    public /* synthetic */ IncrementalKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Incremental incremental = this.f$0;
        NetworkScope networkScope = (NetworkScope) obj;
        switch (i) {
            case 0:
                return ((IncrementalImpl) incremental.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(networkScope)).patches;
            default:
                return (IncrementalImpl) incremental.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(networkScope);
        }
    }
}
