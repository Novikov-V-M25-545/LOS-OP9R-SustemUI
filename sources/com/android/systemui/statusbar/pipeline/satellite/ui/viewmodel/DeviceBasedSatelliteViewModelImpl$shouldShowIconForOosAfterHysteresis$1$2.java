package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2 implements Function1 {
    public static final DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2 INSTANCE = new DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("Waiting ", " seconds before showing the satellite icon", ((LogMessage) obj).getLong1());
    }
}
