package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceViewModel {
    public final boolean animateReveal;
    public final String configKey;
    public final Icon icon;
    public final boolean isActivated;
    public final boolean isClickable;
    public final boolean isDimmed;
    public final boolean isSelected;
    public final boolean isVisible;
    public final Function1 onClicked;
    public final String slotId;
    public final boolean useLongPress;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnClickedParameters {
        public final String configKey;
        public final Expandable$Companion$fromView$1 expandable;
        public final String slotId;

        public OnClickedParameters(String str, Expandable$Companion$fromView$1 expandable$Companion$fromView$1, String str2) {
            this.configKey = str;
            this.expandable = expandable$Companion$fromView$1;
            this.slotId = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OnClickedParameters)) {
                return false;
            }
            OnClickedParameters onClickedParameters = (OnClickedParameters) obj;
            return Intrinsics.areEqual(this.configKey, onClickedParameters.configKey) && this.expandable.equals(onClickedParameters.expandable) && this.slotId.equals(onClickedParameters.slotId);
        }

        public final int hashCode() {
            return this.slotId.hashCode() + ((this.expandable.hashCode() + (this.configKey.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OnClickedParameters(configKey=");
            sb.append(this.configKey);
            sb.append(", expandable=");
            sb.append(this.expandable);
            sb.append(", slotId=");
            return MediaType$$ExternalSyntheticOutline0.m(sb, this.slotId, ")");
        }
    }

    public KeyguardQuickAffordanceViewModel(String str, boolean z, boolean z2, Icon icon, Function1 function1, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2) {
        this.configKey = str;
        this.isVisible = z;
        this.animateReveal = z2;
        this.icon = icon;
        this.onClicked = function1;
        this.isClickable = z3;
        this.isActivated = z4;
        this.isSelected = z5;
        this.useLongPress = z6;
        this.isDimmed = z7;
        this.slotId = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardQuickAffordanceViewModel)) {
            return false;
        }
        KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = (KeyguardQuickAffordanceViewModel) obj;
        return Intrinsics.areEqual(this.configKey, keyguardQuickAffordanceViewModel.configKey) && this.isVisible == keyguardQuickAffordanceViewModel.isVisible && this.animateReveal == keyguardQuickAffordanceViewModel.animateReveal && Intrinsics.areEqual(this.icon, keyguardQuickAffordanceViewModel.icon) && this.onClicked.equals(keyguardQuickAffordanceViewModel.onClicked) && this.isClickable == keyguardQuickAffordanceViewModel.isClickable && this.isActivated == keyguardQuickAffordanceViewModel.isActivated && this.isSelected == keyguardQuickAffordanceViewModel.isSelected && this.useLongPress == keyguardQuickAffordanceViewModel.useLongPress && this.isDimmed == keyguardQuickAffordanceViewModel.isDimmed && this.slotId.equals(keyguardQuickAffordanceViewModel.slotId);
    }

    public final int hashCode() {
        String str = this.configKey;
        return this.slotId.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.onClicked.hashCode() + ((this.icon.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.isVisible), 31, this.animateReveal)) * 31)) * 31, 31, this.isClickable), 31, this.isActivated), 31, this.isSelected), 31, this.useLongPress), 31, this.isDimmed);
    }

    public final String toString() {
        StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("KeyguardQuickAffordanceViewModel(configKey=", this.configKey, ", isVisible=", this.isVisible, ", animateReveal=");
        sbM.append(this.animateReveal);
        sbM.append(", icon=");
        sbM.append(this.icon);
        sbM.append(", onClicked=");
        sbM.append(this.onClicked);
        sbM.append(", isClickable=");
        sbM.append(this.isClickable);
        sbM.append(", isActivated=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isSelected=", ", useLongPress=", sbM, this.isActivated, this.isSelected);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isDimmed=", ", slotId=", sbM, this.useLongPress, this.isDimmed);
        return MediaType$$ExternalSyntheticOutline0.m(sbM, this.slotId, ")");
    }
}
