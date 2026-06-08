package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return CollectionsKt.toList(((Map) obj2).values());
            default:
                Map.Entry entry = (Map.Entry) obj2;
                ((Number) entry.getKey()).intValue();
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = (MobileIconInteractorKairosImpl) entry.getValue();
                MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0 mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0 = new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0(1);
                mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                return mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0;
        }
    }
}
