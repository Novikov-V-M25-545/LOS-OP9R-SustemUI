package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileConnectionsRepository {
    StateFlow getActiveMobileDataRepository();

    StateFlow getActiveMobileDataSubscriptionId();

    Flow getActiveSubChangedInGroupEvent();

    StateFlow getDefaultConnectionIsValidated();

    StateFlow getDefaultDataSubId();

    StateFlow getDefaultDataSubRatConfig();

    Flow getDefaultMobileIconGroup();

    Flow getDefaultMobileIconMapping();

    Flow getHasCarrierMergedConnection();

    boolean getIsAnySimSecure();

    StateFlow getMobileIsDefault();

    MobileConnectionRepository getRepoForSubId(int i);

    StateFlow getSubscriptions();

    Flow isAnySimSecure();

    StateFlow isDeviceEmergencyCallCapable();

    Object isInEcmMode(Continuation continuation);
}
