package com.android.systemui.volume.panel.component.mediaoutput.shared.model;

import android.media.session.MediaSession;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceSession {
    public CharSequence appLabel;
    public boolean canAdjustVolume;
    public String packageName;
    public MediaSession.Token sessionToken;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceSession)) {
            return false;
        }
        MediaDeviceSession mediaDeviceSession = (MediaDeviceSession) obj;
        return Intrinsics.areEqual(this.appLabel, mediaDeviceSession.appLabel) && Intrinsics.areEqual(this.packageName, mediaDeviceSession.packageName) && Intrinsics.areEqual(this.sessionToken, mediaDeviceSession.sessionToken) && this.canAdjustVolume == mediaDeviceSession.canAdjustVolume;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.canAdjustVolume) + ((this.sessionToken.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.appLabel.hashCode() * 31, this.packageName, 31)) * 31);
    }

    public final String toString() {
        CharSequence charSequence = this.appLabel;
        return "MediaDeviceSession(appLabel=" + ((Object) charSequence) + ", packageName=" + this.packageName + ", sessionToken=" + this.sessionToken + ", canAdjustVolume=" + this.canAdjustVolume + ")";
    }
}
