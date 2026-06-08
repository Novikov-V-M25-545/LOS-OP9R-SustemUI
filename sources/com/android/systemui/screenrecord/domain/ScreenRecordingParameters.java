package com.android.systemui.screenrecord.domain;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingParameters {
    public final ScreenRecordingAudioSource audioSource;
    public final MediaProjectionCaptureTarget captureTarget;
    public final int displayId;
    public final boolean hevc;
    public final boolean longerDuration;
    public final boolean lowQuality;
    public final boolean shouldShowTaps;

    public ScreenRecordingParameters(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.captureTarget = mediaProjectionCaptureTarget;
        this.audioSource = screenRecordingAudioSource;
        this.displayId = i;
        this.shouldShowTaps = z;
        this.lowQuality = z2;
        this.longerDuration = z3;
        this.hevc = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenRecordingParameters)) {
            return false;
        }
        ScreenRecordingParameters screenRecordingParameters = (ScreenRecordingParameters) obj;
        return Intrinsics.areEqual(this.captureTarget, screenRecordingParameters.captureTarget) && this.audioSource == screenRecordingParameters.audioSource && this.displayId == screenRecordingParameters.displayId && this.shouldShowTaps == screenRecordingParameters.shouldShowTaps && this.lowQuality == screenRecordingParameters.lowQuality && this.longerDuration == screenRecordingParameters.longerDuration && this.hevc == screenRecordingParameters.hevc;
    }

    public final int hashCode() {
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.captureTarget;
        return Boolean.hashCode(this.hevc) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, (this.audioSource.hashCode() + ((mediaProjectionCaptureTarget == null ? 0 : mediaProjectionCaptureTarget.hashCode()) * 31)) * 31, 31), 31, this.shouldShowTaps), 31, this.lowQuality), 31, this.longerDuration);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenRecordingParameters(captureTarget=");
        sb.append(this.captureTarget);
        sb.append(", audioSource=");
        sb.append(this.audioSource);
        sb.append(", displayId=");
        sb.append(this.displayId);
        sb.append(", shouldShowTaps=");
        sb.append(this.shouldShowTaps);
        sb.append(", lowQuality=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", longerDuration=", ", hevc=", sb, this.lowQuality, this.longerDuration);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.hevc, ")");
    }
}
