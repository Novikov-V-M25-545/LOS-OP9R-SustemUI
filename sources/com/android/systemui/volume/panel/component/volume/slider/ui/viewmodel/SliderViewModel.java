package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SliderViewModel {
    ReadonlyStateFlow getSlider();

    SliderHapticsViewModel.Factory getSliderHapticsViewModelFactory();

    void onValueChangeFinished();

    void onValueChanged(SliderState sliderState, float f);

    void toggleMuted(SliderState sliderState);
}
