package com.google.android.material.slider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BaseSlider$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ Slider f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Slider slider = this.f$0;
        slider.activeThumbIdx = -1;
        slider.invalidate();
    }
}
