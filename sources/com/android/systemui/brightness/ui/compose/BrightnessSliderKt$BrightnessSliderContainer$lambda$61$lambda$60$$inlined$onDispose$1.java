package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessSliderKt$BrightnessSliderContainer$lambda$61$lambda$60$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ BrightnessSliderViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        BrightnessSliderViewModel brightnessSliderViewModel = this.$viewModel$inlined;
        if (brightnessSliderViewModel.supportsMirroring) {
            ((BrightnessMirrorShowingInteractor) brightnessSliderViewModel.brightnessMirrorShowingInteractorLazy.get()).setMirrorShowing(false);
        }
    }
}
