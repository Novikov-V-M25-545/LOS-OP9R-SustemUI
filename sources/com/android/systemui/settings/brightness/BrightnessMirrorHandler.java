package com.android.systemui.settings.brightness;

import com.android.systemui.statusbar.policy.BrightnessMirrorController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BrightnessMirrorHandler {
    public BrightnessController brightnessController;
    public BrightnessMirrorHandler$brightnessMirrorListener$1 brightnessMirrorListener;
    public BrightnessMirrorController mirrorController;

    public final void updateBrightnessMirror() {
        BrightnessController brightnessController = this.brightnessController;
        BrightnessMirrorController brightnessMirrorController = this.mirrorController;
        BrightnessSliderController brightnessSliderController = (BrightnessSliderController) brightnessController.mControl;
        brightnessSliderController.mMirrorController = brightnessMirrorController;
        if (brightnessMirrorController != null) {
            brightnessSliderController.setMirror(brightnessMirrorController.mToggleSliderController);
        } else {
            brightnessSliderController.setMirror(null);
        }
    }
}
