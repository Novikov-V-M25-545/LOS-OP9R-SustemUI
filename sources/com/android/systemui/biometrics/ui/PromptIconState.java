package com.android.systemui.biometrics.ui;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptIconState {
    public final BiometricAuthIconViewModel.BiometricAuthModalities activeBiometricAuthType;
    public final int asset;
    public final int contentDescriptionId;
    public final float rotation;
    public final boolean shouldAnimate;
    public final boolean shouldLoop;
    public final boolean showingError;

    public PromptIconState(int i, boolean z, boolean z2, int i2, float f, BiometricAuthIconViewModel.BiometricAuthModalities biometricAuthModalities, boolean z3) {
        this.asset = i;
        this.shouldAnimate = z;
        this.shouldLoop = z2;
        this.contentDescriptionId = i2;
        this.rotation = f;
        this.activeBiometricAuthType = biometricAuthModalities;
        this.showingError = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromptIconState)) {
            return false;
        }
        PromptIconState promptIconState = (PromptIconState) obj;
        return this.asset == promptIconState.asset && this.shouldAnimate == promptIconState.shouldAnimate && this.shouldLoop == promptIconState.shouldLoop && this.contentDescriptionId == promptIconState.contentDescriptionId && Float.compare(this.rotation, promptIconState.rotation) == 0 && this.activeBiometricAuthType == promptIconState.activeBiometricAuthType && this.showingError == promptIconState.showingError;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showingError) + ((this.activeBiometricAuthType.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.contentDescriptionId, TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.asset) * 31, 31, this.shouldAnimate), 31, this.shouldLoop), 31), this.rotation, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("PromptIconState(asset=", this.asset, ", shouldAnimate=", this.shouldAnimate, ", shouldLoop=");
        sbM.append(this.shouldLoop);
        sbM.append(", contentDescriptionId=");
        sbM.append(this.contentDescriptionId);
        sbM.append(", rotation=");
        sbM.append(this.rotation);
        sbM.append(", activeBiometricAuthType=");
        sbM.append(this.activeBiometricAuthType);
        sbM.append(", showingError=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, this.showingError, ")");
    }
}
