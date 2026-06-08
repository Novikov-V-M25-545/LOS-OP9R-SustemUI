package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileConnectionsRepositoryKairos {
    State getActiveMobileDataRepository();

    State getActiveMobileDataSubscriptionId();

    Events getActiveSubChangedInGroupEvent();

    State getDefaultConnectionIsValidated();

    State getDefaultDataSubId();

    State getDefaultDataSubRatConfig();

    State getDefaultMobileIconGroup();

    State getDefaultMobileIconMapping();

    State getHasCarrierMergedConnection();

    Incremental getMobileConnectionsBySubId();

    State getMobileIsDefault();

    State getSubscriptions();

    State isAnySimSecure();

    State isDeviceEmergencyCallCapable();

    State isInEcmMode();
}
