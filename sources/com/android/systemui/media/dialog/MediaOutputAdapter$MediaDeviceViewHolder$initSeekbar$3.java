package com.android.systemui.media.dialog;

import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.Slider;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3 implements Slider.OnSliderTouchListener {
    public /* synthetic */ Function0 $settleCallback;
    public /* synthetic */ MediaOutputAdapter this$0;

    @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
    public final void onStartTrackingTouch(BaseSlider baseSlider) {
        this.this$0.mIsDragging = true;
    }

    @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
    public final void onStopTrackingTouch(BaseSlider baseSlider) {
        this.this$0.mIsDragging = false;
        this.$settleCallback.invoke();
    }
}
