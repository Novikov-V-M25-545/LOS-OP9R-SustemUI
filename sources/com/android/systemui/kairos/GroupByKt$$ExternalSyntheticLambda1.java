package com.android.systemui.kairos;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1;
import java.util.Collections;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GroupByKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Pair pair = new Pair(this.f$0.invoke((TransactionScope) obj, obj2), obj2);
        return Collections.singletonMap(pair.getFirst(), pair.getSecond());
    }
}
