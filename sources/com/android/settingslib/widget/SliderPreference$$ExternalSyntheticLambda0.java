package com.android.settingslib.widget;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderPreference f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        SliderPreference sliderPreference = this.f$0;
        switch (i) {
            case 0:
                int i2 = sliderPreference.mSliderValue;
                if (i2 > 0) {
                    sliderPreference.setValueInternal$1(i2 - sliderPreference.mSliderIncrement, true);
                }
                break;
            default:
                int i3 = sliderPreference.mSliderValue;
                if (i3 < sliderPreference.mMax) {
                    sliderPreference.setValueInternal$1(i3 + sliderPreference.mSliderIncrement, true);
                }
                break;
        }
    }
}
