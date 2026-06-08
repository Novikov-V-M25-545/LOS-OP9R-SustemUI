package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) obj2;
                num.intValue();
                return (DemoMobileConnectionRepositoryKairos) ((Map) obj3).get(num);
            case 1:
                return (Set) ((Function1) obj2).invoke((Set) obj3);
            default:
                Set set = (Set) obj2;
                Integer num2 = (Integer) obj3;
                return num2 != null ? SetsKt.plus(set, num2) : set;
        }
    }
}
