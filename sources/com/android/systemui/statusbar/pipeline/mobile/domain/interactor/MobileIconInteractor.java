package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.log.table.TableLogBuffer;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileIconInteractor {
    Flow getActivity();

    Flow getAlwaysShowDataRatIcon();

    Flow getCarrierName();

    Flow getCarrierNetworkChangeActive();

    Flow getMobileIsDefault();

    Flow getNetworkName();

    Flow getNetworkTypeIconGroup();

    Flow getShowSliceAttribution();

    Flow getSignalLevelIcon();

    int getSubscriptionId();

    TableLogBuffer getTableLogBuffer();

    Flow isAllowedDuringAirplaneMode();

    Flow isDataConnected();

    Flow isDataEnabled();

    Flow isEmergencyOnly();

    Flow isForceHidden();

    Flow isInService();

    Flow isNonTerrestrial();

    Flow isRoaming();

    Flow isSingleCarrier();
}
