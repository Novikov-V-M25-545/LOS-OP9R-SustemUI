package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileIconsInteractor {
    StateFlow getActiveDataIconInteractor();

    StateFlow getActiveMobileDataSubscriptionId();

    StateFlow getDefaultDataSubId$1();

    Flow getFilteredSubscriptions();

    StateFlow getIcons();

    MobileIconInteractor getMobileConnectionInteractorForSubId(int i);

    StateFlow isDeviceInEmergencyCallsOnlyMode();

    StateFlow isSingleCarrier();

    Flow isStackable();
}
