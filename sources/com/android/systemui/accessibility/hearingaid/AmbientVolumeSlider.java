package com.android.systemui.accessibility.hearingaid;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.Slider;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AmbientVolumeSlider extends LinearLayout {
    public List mChangeListeners;
    public Slider mSlider;
    public AnonymousClass2 mSliderChangeListener;
    public AnonymousClass1 mSliderTouchListener;
    public TextView mTitle;
    public boolean mTrackingTouch;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Slider.OnSliderTouchListener {
        public /* synthetic */ AmbientVolumeSlider this$0;

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStartTrackingTouch(BaseSlider baseSlider) {
            this.this$0.mTrackingTouch = true;
        }

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStopTrackingTouch(BaseSlider baseSlider) {
            AmbientVolumeSlider ambientVolumeSlider = this.this$0;
            ambientVolumeSlider.mTrackingTouch = false;
            int iRound = Math.round(((Slider) baseSlider).getValue());
            Iterator it = ambientVolumeSlider.mChangeListeners.iterator();
            while (it.hasNext()) {
                ((AmbientVolumeLayout$$ExternalSyntheticLambda0) it.next()).onValueChange(ambientVolumeSlider, iRound);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Slider.OnChangeListener {
        public /* synthetic */ AmbientVolumeSlider this$0;

        @Override // com.google.android.material.slider.Slider.OnChangeListener
        public final void onValueChange(BaseSlider baseSlider, float f, boolean z) {
            AmbientVolumeSlider ambientVolumeSlider = this.this$0;
            if (!z || ambientVolumeSlider.mTrackingTouch) {
                return;
            }
            int iRound = Math.round(f);
            Iterator it = ambientVolumeSlider.mChangeListeners.iterator();
            while (it.hasNext()) {
                ((AmbientVolumeLayout$$ExternalSyntheticLambda0) it.next()).onValueChange(ambientVolumeSlider, iRound);
            }
        }
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.mSlider.isEnabled();
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        this.mSlider.setEnabled(z);
    }
}
