package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ MobileIconsViewModelKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.f$0;
        Map.Entry entry = (Map.Entry) obj2;
        int iIntValue = ((Number) entry.getKey()).intValue();
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = (MobileIconInteractorKairosImpl) entry.getValue();
        MobileIconsViewModelKairos$$ExternalSyntheticLambda7 mobileIconsViewModelKairos$$ExternalSyntheticLambda7 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda7();
        mobileIconsViewModelKairos$$ExternalSyntheticLambda7.f$0 = mobileIconsViewModelKairos;
        mobileIconsViewModelKairos$$ExternalSyntheticLambda7.f$1 = iIntValue;
        mobileIconsViewModelKairos$$ExternalSyntheticLambda7.f$2 = mobileIconInteractorKairosImpl;
        VarHandle.storeStoreFence();
        return mobileIconsViewModelKairos$$ExternalSyntheticLambda7;
    }
}
