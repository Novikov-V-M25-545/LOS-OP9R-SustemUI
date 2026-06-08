package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureIcons {
    public Icon appWindow;
    public Icon deviceAudio;
    public Icon frontCamera;
    public Icon fullscreen;
    public Icon microphone;
    public Icon moreOptions;
    public Icon region;
    public Icon screenRecord;
    public Icon screenshotToolbar;
    public Icon screenshotToolbarUnselected;
    public Icon showClicks;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenCaptureIcons)) {
            return false;
        }
        ScreenCaptureIcons screenCaptureIcons = (ScreenCaptureIcons) obj;
        return Intrinsics.areEqual(this.screenshotToolbar, screenCaptureIcons.screenshotToolbar) && Intrinsics.areEqual(this.screenshotToolbarUnselected, screenCaptureIcons.screenshotToolbarUnselected) && Intrinsics.areEqual(this.screenRecord, screenCaptureIcons.screenRecord) && Intrinsics.areEqual(this.fullscreen, screenCaptureIcons.fullscreen) && Intrinsics.areEqual(this.region, screenCaptureIcons.region) && Intrinsics.areEqual(this.appWindow, screenCaptureIcons.appWindow) && Intrinsics.areEqual(this.moreOptions, screenCaptureIcons.moreOptions) && Intrinsics.areEqual(this.showClicks, screenCaptureIcons.showClicks) && Intrinsics.areEqual(this.deviceAudio, screenCaptureIcons.deviceAudio) && Intrinsics.areEqual(this.microphone, screenCaptureIcons.microphone) && Intrinsics.areEqual(this.frontCamera, screenCaptureIcons.frontCamera);
    }

    public final int hashCode() {
        return this.frontCamera.hashCode() + ((this.microphone.hashCode() + ((this.deviceAudio.hashCode() + ((this.showClicks.hashCode() + ((this.moreOptions.hashCode() + ((this.appWindow.hashCode() + ((this.region.hashCode() + ((this.fullscreen.hashCode() + ((this.screenRecord.hashCode() + ((this.screenshotToolbarUnselected.hashCode() + (this.screenshotToolbar.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ScreenCaptureIcons(screenshotToolbar=" + this.screenshotToolbar + ", screenshotToolbarUnselected=" + this.screenshotToolbarUnselected + ", screenRecord=" + this.screenRecord + ", fullscreen=" + this.fullscreen + ", region=" + this.region + ", appWindow=" + this.appWindow + ", moreOptions=" + this.moreOptions + ", showClicks=" + this.showClicks + ", deviceAudio=" + this.deviceAudio + ", microphone=" + this.microphone + ", frontCamera=" + this.frontCamera + ")";
    }
}
