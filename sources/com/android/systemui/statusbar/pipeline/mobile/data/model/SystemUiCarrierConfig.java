package com.android.systemui.statusbar.pipeline.mobile.data.model;

import android.os.PersistableBundle;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemUiCarrierConfig {
    public final ReadonlyStateFlow allowNetworkSliceIndicator;
    public boolean isUsingDefault = true;
    public final ReadonlyStateFlow shouldInflateSignalStrength;
    public final ReadonlyStateFlow showOperatorNameInStatusBar;
    public final List trackedConfigs;

    public SystemUiCarrierConfig(PersistableBundle persistableBundle) {
        BooleanCarrierConfig booleanCarrierConfig = new BooleanCarrierConfig("inflate_signal_strength_bool", persistableBundle);
        this.shouldInflateSignalStrength = booleanCarrierConfig.config;
        BooleanCarrierConfig booleanCarrierConfig2 = new BooleanCarrierConfig("show_operator_name_in_statusbar_bool", persistableBundle);
        this.showOperatorNameInStatusBar = booleanCarrierConfig2.config;
        BooleanCarrierConfig booleanCarrierConfig3 = new BooleanCarrierConfig("show_5g_slice_icon_bool", persistableBundle);
        this.allowNetworkSliceIndicator = booleanCarrierConfig3.config;
        this.trackedConfigs = Arrays.asList(booleanCarrierConfig, booleanCarrierConfig2, booleanCarrierConfig3);
    }

    public final void processNewCarrierConfig(PersistableBundle persistableBundle) {
        this.isUsingDefault = false;
        for (BooleanCarrierConfig booleanCarrierConfig : this.trackedConfigs) {
            StateFlowImpl stateFlowImpl = booleanCarrierConfig._configValue;
            Boolean boolValueOf = Boolean.valueOf(persistableBundle.getBoolean(booleanCarrierConfig.key));
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, boolValueOf);
        }
    }

    public final String toString() {
        return CollectionsKt.joinToString$default(this.trackedConfigs, null, null, null, new SystemUiCarrierConfig$$ExternalSyntheticLambda0(0), 31);
    }

    public static /* synthetic */ void isUsingDefault$annotations() {
    }
}
