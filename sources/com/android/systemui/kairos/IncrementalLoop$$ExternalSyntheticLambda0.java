package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.NetworkScope;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IncrementalLoop$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ IncrementalLoop f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return (IncrementalImpl) ((Incremental) this.f$0.deferred.getValue()).getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect((NetworkScope) obj);
    }
}
