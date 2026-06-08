package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SubscriptionModel subscriptionModel = (SubscriptionModel) obj;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(subscriptionModel.profileClass != 1);
            case 1:
                return Boolean.valueOf(!subscriptionModel.isExclusivelyNonTerrestrial);
            default:
                return Integer.valueOf(subscriptionModel.subscriptionId);
        }
    }
}
