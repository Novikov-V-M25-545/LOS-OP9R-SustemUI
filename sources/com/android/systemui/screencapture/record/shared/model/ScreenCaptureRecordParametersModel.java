package com.android.systemui.screencapture.record.shared.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureRecordParametersModel {
    public final ScreenRecordingAudioSource audioSource;
    public final boolean shouldShowFrontCamera;
    public final boolean shouldShowTaps;
    public final ScreenCaptureTarget.Fullscreen target;

    public ScreenCaptureRecordParametersModel(ScreenCaptureTarget.Fullscreen fullscreen, ScreenRecordingAudioSource screenRecordingAudioSource, boolean z, boolean z2) {
        this.target = fullscreen;
        this.audioSource = screenRecordingAudioSource;
        this.shouldShowTaps = z;
        this.shouldShowFrontCamera = z2;
    }

    public static ScreenCaptureRecordParametersModel copy$default(ScreenCaptureRecordParametersModel screenCaptureRecordParametersModel, ScreenRecordingAudioSource screenRecordingAudioSource, boolean z, boolean z2, int i) {
        ScreenCaptureTarget.Fullscreen fullscreen = screenCaptureRecordParametersModel.target;
        if ((i & 2) != 0) {
            screenRecordingAudioSource = screenCaptureRecordParametersModel.audioSource;
        }
        if ((i & 4) != 0) {
            z = screenCaptureRecordParametersModel.shouldShowTaps;
        }
        if ((i & 8) != 0) {
            z2 = screenCaptureRecordParametersModel.shouldShowFrontCamera;
        }
        screenCaptureRecordParametersModel.getClass();
        screenCaptureRecordParametersModel.getClass();
        screenCaptureRecordParametersModel.getClass();
        screenCaptureRecordParametersModel.getClass();
        return new ScreenCaptureRecordParametersModel(fullscreen, screenRecordingAudioSource, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenCaptureRecordParametersModel)) {
            return false;
        }
        ScreenCaptureRecordParametersModel screenCaptureRecordParametersModel = (ScreenCaptureRecordParametersModel) obj;
        return this.target.equals(screenCaptureRecordParametersModel.target) && this.audioSource == screenCaptureRecordParametersModel.audioSource && this.shouldShowTaps == screenCaptureRecordParametersModel.shouldShowTaps && this.shouldShowFrontCamera == screenCaptureRecordParametersModel.shouldShowFrontCamera;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.audioSource.hashCode() + (Integer.hashCode(this.target.displayId) * 31)) * 31, 31, this.shouldShowTaps), 31, this.shouldShowFrontCamera), 31, false), 31, false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenCaptureRecordParametersModel(target=");
        sb.append(this.target);
        sb.append(", audioSource=");
        sb.append(this.audioSource);
        sb.append(", shouldShowTaps=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", shouldShowFrontCamera=", ", lowQuality=false, longerDuration=false, hevc=false)", sb, this.shouldShowTaps, this.shouldShowFrontCamera);
    }
}
