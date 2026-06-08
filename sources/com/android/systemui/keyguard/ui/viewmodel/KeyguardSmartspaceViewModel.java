package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardSmartspaceInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSmartspaceViewModel {
    public final ReadonlyStateFlow bcSmartspaceVisibility;
    public final boolean isDateWeatherDecoupled;
    public final ReadonlyStateFlow isFullWidthShade;
    public final boolean isSmartspaceEnabled;
    public final ReadonlyStateFlow isWeatherEnabled;
    public final ReadonlyStateFlow isWeatherVisible;

    public KeyguardSmartspaceViewModel(CoroutineScope coroutineScope, LockscreenSmartspaceController lockscreenSmartspaceController, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceInteractor keyguardSmartspaceInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        this.isSmartspaceEnabled = lockscreenSmartspaceController.isEnabled;
        ReadonlyStateFlow readonlyStateFlow = keyguardSmartspaceInteractor.isWeatherEnabled;
        this.isWeatherEnabled = readonlyStateFlow;
        this.isDateWeatherDecoupled = lockscreenSmartspaceController.isDateWeatherDecoupled;
        ReadonlyStateFlow readonlyStateFlow2 = keyguardClockViewModel.hasCustomWeatherDataDisplay;
        ReadonlyStateFlow readonlyStateFlow3 = keyguardClockViewModel.isLargeClockVisible;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlyStateFlow2, readonlyStateFlow3, new KeyguardSmartspaceViewModel$isDateVisible$1(3, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        ReadonlyStateFlow readonlyStateFlow4 = keyguardClockViewModel.hasCustomWeatherDataDisplay;
        FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, coroutineScope, startedWhileSubscribedWhileSubscribed, Boolean.valueOf((((Boolean) readonlyStateFlow4.$$delegate_0.getValue()).booleanValue() && ((Boolean) readonlyStateFlow3.$$delegate_0.getValue()).booleanValue()) ? false : true));
        this.isWeatherVisible = FlowKt.stateIn(FlowKt.combine(readonlyStateFlow, readonlyStateFlow4, readonlyStateFlow3, new KeyguardSmartspaceViewModel$isWeatherVisible$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(!(((Boolean) readonlyStateFlow4.$$delegate_0.getValue()).booleanValue() && ((Boolean) readonlyStateFlow3.$$delegate_0.getValue()).booleanValue()) && ((Boolean) keyguardSmartspaceInteractor.isWeatherEnabled.$$delegate_0.getValue()).booleanValue()));
        this.bcSmartspaceVisibility = keyguardSmartspaceInteractor.bcSmartspaceVisibility;
        this.isFullWidthShade = shadeModeInteractorImpl.isFullWidthShade;
    }
}
