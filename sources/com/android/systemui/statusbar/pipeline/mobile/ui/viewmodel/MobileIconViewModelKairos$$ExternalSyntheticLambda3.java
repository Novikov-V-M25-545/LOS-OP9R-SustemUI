package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconViewModelKairos$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ MobileIconViewModelKairos f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MobileIconViewModelKairos mobileIconViewModelKairos = this.f$0;
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = mobileIconViewModelKairos.iconInteractor;
        State state = mobileIconViewModelKairos.isAirplaneMode;
        CarrierBasedSatelliteViewModelKairosImpl carrierBasedSatelliteViewModelKairosImpl = new CarrierBasedSatelliteViewModelKairosImpl();
        carrierBasedSatelliteViewModelKairosImpl.iconInteractor = mobileIconInteractorKairosImpl;
        carrierBasedSatelliteViewModelKairosImpl.isVisible = StateKt.map(state, new CarrierBasedSatelliteViewModelKairosImpl$$ExternalSyntheticLambda0());
        carrierBasedSatelliteViewModelKairosImpl.contentDescription = StateKt.stateOf(null);
        Boolean bool = Boolean.FALSE;
        carrierBasedSatelliteViewModelKairosImpl.roaming = StateKt.stateOf(bool);
        carrierBasedSatelliteViewModelKairosImpl.networkTypeIcon = StateKt.stateOf(null);
        carrierBasedSatelliteViewModelKairosImpl.networkTypeBackground = StateKt.stateOf(null);
        carrierBasedSatelliteViewModelKairosImpl.activityInVisible = StateKt.stateOf(bool);
        carrierBasedSatelliteViewModelKairosImpl.activityOutVisible = StateKt.stateOf(bool);
        carrierBasedSatelliteViewModelKairosImpl.activityContainerVisible = StateKt.stateOf(bool);
        VarHandle.storeStoreFence();
        return carrierBasedSatelliteViewModelKairosImpl;
    }
}
