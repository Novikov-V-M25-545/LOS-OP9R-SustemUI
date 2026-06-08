package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewClockViewModel {
    public StateFlowImpl _showClock;
    public KeyguardPreviewInteractor interactor;
    public KeyguardClockViewModel keyguardClockViewModel;
    public FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 previewClockSize;
    public ReadonlyStateFlow showClock;

    public final boolean shouldSmallDateWeatherBeBelowLargeClock() {
        return ((Boolean) this.keyguardClockViewModel.shouldDateWeatherBeBelowLargeClock.$$delegate_0.getValue()).booleanValue();
    }
}
