package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.telephony.CellSignalStrength;
import com.android.systemui.log.table.TableLogBuffer;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileConnectionRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DEFAULT_NUM_LEVELS = CellSignalStrength.getNumSignalStrengthLevels();

        public static ReadonlyStateFlow createNumberOfLevelsFlow(CoroutineScope coroutineScope, StateFlow stateFlow, StateFlow stateFlow2) {
            return FlowKt.stateIn(FlowKt.flowCombine(stateFlow2, stateFlow, new MobileConnectionRepository$Companion$createNumberOfLevelsFlow$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlow2.getValue());
        }
    }

    StateFlow getAllowNetworkSliceIndicator();

    StateFlow getCarrierId();

    StateFlow getCarrierName();

    StateFlow getCarrierNetworkChangeActive();

    StateFlow getCdmaLevel();

    StateFlow getCdmaRoaming();

    StateFlow getDataActivityDirection();

    StateFlow getDataConnectionState();

    StateFlow getDataEnabled();

    StateFlow getHasPrioritizedNetworkCapabilities();

    StateFlow getInflateSignalStrength();

    StateFlow getNetworkName();

    StateFlow getNumberOfLevels();

    StateFlow getOperatorAlphaShort();

    StateFlow getPrimaryLevel();

    StateFlow getResolvedNetworkType();

    StateFlow getSatelliteLevel();

    int getSubId();

    TableLogBuffer getTableLogBuffer();

    StateFlow isAllowedDuringAirplaneMode();

    StateFlow isEmergencyOnly();

    StateFlow isGsm();

    Object isInEcmMode(Continuation continuation);

    StateFlow isInService();

    StateFlow isNonTerrestrial();

    StateFlow isRoaming();

    void setDataEnabled(boolean z);
}
