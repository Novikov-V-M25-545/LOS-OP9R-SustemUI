package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.telephony.CellSignalStrength;
import com.android.systemui.kairos.State;
import com.android.systemui.log.table.TableLogBuffer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileConnectionRepositoryKairos {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DEFAULT_NUM_LEVELS = CellSignalStrength.getNumSignalStrengthLevels();
    }

    State getAllowNetworkSliceIndicator();

    State getCarrierId();

    State getCarrierName();

    State getCarrierNetworkChangeActive();

    State getCdmaLevel();

    State getCdmaRoaming();

    State getDataActivityDirection();

    State getDataConnectionState();

    State getDataEnabled();

    State getHasPrioritizedNetworkCapabilities();

    State getInflateSignalStrength();

    State getNetworkName();

    State getNumberOfLevels();

    State getOperatorAlphaShort();

    State getPrimaryLevel();

    State getResolvedNetworkType();

    State getSatelliteLevel();

    int getSubId();

    TableLogBuffer getTableLogBuffer();

    State isAllowedDuringAirplaneMode();

    State isEmergencyOnly();

    State isGsm();

    State isInEcmMode();

    State isInService();

    State isNonTerrestrial();

    State isRoaming();

    void setDataEnabled(boolean z);
}
