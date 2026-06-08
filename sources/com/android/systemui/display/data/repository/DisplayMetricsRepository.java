package com.android.systemui.display.data.repository;

import android.content.Context;
import android.util.DisplayMetrics;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayMetricsRepository {
    public DisplayMetricsRepository(CoroutineScope coroutineScope, ConfigurationController configurationController, DisplayMetrics displayMetrics, Context context, LogBuffer logBuffer) {
        FlowKt.stateIn(FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new DisplayMetricsRepository$displayMetrics$1(configurationController, context, displayMetrics, null)), new DisplayMetricsRepository$displayMetrics$2(logBuffer, null)), coroutineScope, SharingStarted.Companion.Eagerly, displayMetrics);
    }
}
