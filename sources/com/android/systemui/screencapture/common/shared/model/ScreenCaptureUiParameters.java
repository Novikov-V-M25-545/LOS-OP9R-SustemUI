package com.android.systemui.screencapture.common.shared.model;

import android.os.IBinder;
import android.os.ResultReceiver;
import android.os.UserHandle;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureUiParameters {
    public final int hostAppUid;
    public final UserHandle hostAppUserHandle;
    public final boolean isUserConsentRequired;
    public final IBinder mediaProjection;
    public final ResultReceiver resultReceiver;
    public final ScreenCaptureType screenCaptureType;

    public ScreenCaptureUiParameters(ScreenCaptureType screenCaptureType, boolean z, UserHandle userHandle, int i, int i2) {
        z = (i2 & 2) != 0 ? false : z;
        userHandle = (i2 & 16) != 0 ? UserHandle.CURRENT : userHandle;
        i = (i2 & 32) != 0 ? 0 : i;
        this.screenCaptureType = screenCaptureType;
        this.isUserConsentRequired = z;
        this.resultReceiver = null;
        this.mediaProjection = null;
        this.hostAppUserHandle = userHandle;
        this.hostAppUid = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenCaptureUiParameters)) {
            return false;
        }
        ScreenCaptureUiParameters screenCaptureUiParameters = (ScreenCaptureUiParameters) obj;
        return this.screenCaptureType == screenCaptureUiParameters.screenCaptureType && this.isUserConsentRequired == screenCaptureUiParameters.isUserConsentRequired && Intrinsics.areEqual(this.resultReceiver, screenCaptureUiParameters.resultReceiver) && Intrinsics.areEqual(this.mediaProjection, screenCaptureUiParameters.mediaProjection) && Intrinsics.areEqual(this.hostAppUserHandle, screenCaptureUiParameters.hostAppUserHandle) && this.hostAppUid == screenCaptureUiParameters.hostAppUid;
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(this.screenCaptureType.hashCode() * 31, 31, this.isUserConsentRequired);
        ResultReceiver resultReceiver = this.resultReceiver;
        int iHashCode = (iM + (resultReceiver == null ? 0 : resultReceiver.hashCode())) * 31;
        IBinder iBinder = this.mediaProjection;
        int iHashCode2 = iBinder != null ? iBinder.hashCode() : 0;
        return KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.hostAppUid, (this.hostAppUserHandle.hashCode() + ((iHashCode + iHashCode2) * 31)) * 31, 31);
    }

    public final String toString() {
        return "ScreenCaptureUiParameters(screenCaptureType=" + this.screenCaptureType + ", isUserConsentRequired=" + this.isUserConsentRequired + ", resultReceiver=" + this.resultReceiver + ", mediaProjection=" + this.mediaProjection + ", hostAppUserHandle=" + this.hostAppUserHandle + ", hostAppUid=" + this.hostAppUid + ", largeScreenParameters=null)";
    }
}
