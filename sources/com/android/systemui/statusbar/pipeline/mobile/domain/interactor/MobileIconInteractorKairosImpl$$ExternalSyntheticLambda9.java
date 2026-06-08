package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 implements Function3 {
    public /* synthetic */ MobileIconInteractorKairosImpl f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$0;
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj2;
        Integer num = (Integer) obj3;
        int iIntValue = num.intValue();
        if (!MobileIconCarrierIdOverridesImpl.MAPPING.containsKey(num)) {
            return new NetworkTypeIconModel.DefaultIcon(signalIcon$MobileIconGroup);
        }
        int overrideFor = MobileIconCarrierIdOverridesImpl.getOverrideFor(iIntValue, mobileIconInteractorKairosImpl.context.getResources(), signalIcon$MobileIconGroup.name);
        return overrideFor > 0 ? new NetworkTypeIconModel.OverriddenIcon(signalIcon$MobileIconGroup, overrideFor) : new NetworkTypeIconModel.DefaultIcon(signalIcon$MobileIconGroup);
    }
}
