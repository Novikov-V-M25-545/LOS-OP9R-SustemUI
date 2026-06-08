package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        Pair pair = (Pair) obj;
        switch (i) {
            case 0:
                return new Pair((Integer) pair.component1(), SetsKt.minus((Set) pair.component2(), Integer.valueOf(i2)));
            case 1:
                return new Pair((Integer) pair.component1(), SetsKt.plus((Set) pair.component2(), Integer.valueOf(i2)));
            default:
                return new Pair(Integer.valueOf(i2), (Set) pair.component2());
        }
    }
}
