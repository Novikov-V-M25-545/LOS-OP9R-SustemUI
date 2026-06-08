package com.android.systemui.mediaprojection.permission;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenShareOption {
    public final int displayId;
    public final String displayName;
    public final int mode;
    public final String spinnerDisabledText;
    public final int spinnerText;
    public final int startButtonText;
    public final int warningText;

    public ScreenShareOption(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2) {
        i5 = (i6 & 16) != 0 ? 0 : i5;
        str = (i6 & 32) != 0 ? null : str;
        str2 = (i6 & 64) != 0 ? null : str2;
        this.mode = i;
        this.spinnerText = i2;
        this.warningText = i3;
        this.startButtonText = i4;
        this.displayId = i5;
        this.spinnerDisabledText = str;
        this.displayName = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenShareOption)) {
            return false;
        }
        ScreenShareOption screenShareOption = (ScreenShareOption) obj;
        return this.mode == screenShareOption.mode && this.spinnerText == screenShareOption.spinnerText && this.warningText == screenShareOption.warningText && this.startButtonText == screenShareOption.startButtonText && this.displayId == screenShareOption.displayId && Intrinsics.areEqual(this.spinnerDisabledText, screenShareOption.spinnerDisabledText) && Intrinsics.areEqual(this.displayName, screenShareOption.displayName);
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.startButtonText, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.warningText, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.spinnerText, Integer.hashCode(this.mode) * 31, 31), 31), 31), 31);
        String str = this.spinnerDisabledText;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.displayName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.mode, this.spinnerText, "ScreenShareOption(mode=", ", spinnerText=", ", warningText=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, this.warningText, ", startButtonText=", this.startButtonText, ", displayId=");
        sbM.append(this.displayId);
        sbM.append(", spinnerDisabledText=");
        sbM.append(this.spinnerDisabledText);
        sbM.append(", displayName=");
        return MediaType$$ExternalSyntheticOutline0.m(sbM, this.displayName, ")");
    }
}
