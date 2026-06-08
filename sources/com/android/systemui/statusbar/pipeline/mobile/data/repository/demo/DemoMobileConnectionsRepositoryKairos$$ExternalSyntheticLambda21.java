package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        Set set = (Set) obj;
        switch (i) {
            case 0:
                return SetsKt.plus(set, Integer.valueOf(i2));
            default:
                return SetsKt.minus(set, Integer.valueOf(i2));
        }
    }
}
