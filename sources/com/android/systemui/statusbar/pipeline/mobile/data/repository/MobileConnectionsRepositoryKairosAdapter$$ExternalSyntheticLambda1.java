package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return CollectionsKt.toList((Collection) obj2);
            default:
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) ((Map.Entry) obj2).getValue();
                MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0(2);
                mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                return mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0;
        }
    }
}
