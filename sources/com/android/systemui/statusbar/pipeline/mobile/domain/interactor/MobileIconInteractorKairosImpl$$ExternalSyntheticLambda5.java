package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconInteractorKairosImpl$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ MobileIconInteractorKairosImpl f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$0;
        return ((Boolean) obj2).booleanValue() ? mobileIconInteractorKairosImpl.satelliteIcon : mobileIconInteractorKairosImpl.cellularIcon;
    }
}
