package com.android.systemui.volume.dialog.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogStreamModel {
    public final boolean isActive;
    public final boolean isDynamic;
    public final int level;
    public final int levelMax;
    public final int levelMin;
    public final boolean muteSupported;
    public final boolean muted;
    public final int name;
    public final String remoteLabel;
    public final boolean routedToBluetooth;
    public final int stream;

    public VolumeDialogStreamModel(int i, boolean z, boolean z2, int i2, int i3, int i4, boolean z3, boolean z4, int i5, String str, boolean z5) {
        this.stream = i;
        this.isDynamic = z;
        this.isActive = z2;
        this.level = i2;
        this.levelMin = i3;
        this.levelMax = i4;
        this.muted = z3;
        this.muteSupported = z4;
        this.name = i5;
        this.remoteLabel = str;
        this.routedToBluetooth = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogStreamModel)) {
            return false;
        }
        VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
        return this.stream == volumeDialogStreamModel.stream && this.isDynamic == volumeDialogStreamModel.isDynamic && this.isActive == volumeDialogStreamModel.isActive && this.level == volumeDialogStreamModel.level && this.levelMin == volumeDialogStreamModel.levelMin && this.levelMax == volumeDialogStreamModel.levelMax && this.muted == volumeDialogStreamModel.muted && this.muteSupported == volumeDialogStreamModel.muteSupported && this.name == volumeDialogStreamModel.name && Intrinsics.areEqual(this.remoteLabel, volumeDialogStreamModel.remoteLabel) && this.routedToBluetooth == volumeDialogStreamModel.routedToBluetooth;
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.name, TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.levelMax, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.levelMin, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.level, TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.stream) * 31, 31, this.isDynamic), 31, this.isActive), 31), 31), 31), 31, this.muted), 31, this.muteSupported), 31);
        String str = this.remoteLabel;
        return Boolean.hashCode(this.routedToBluetooth) + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("VolumeDialogStreamModel(stream=", this.stream, ", isDynamic=", this.isDynamic, ", isActive=");
        sbM.append(this.isActive);
        sbM.append(", level=");
        sbM.append(this.level);
        sbM.append(", levelMin=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, this.levelMin, ", levelMax=", this.levelMax, ", muted=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", muteSupported=", ", name=", sbM, this.muted, this.muteSupported);
        sbM.append(this.name);
        sbM.append(", remoteLabel=");
        sbM.append(this.remoteLabel);
        sbM.append(", routedToBluetooth=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, this.routedToBluetooth, ")");
    }
}
