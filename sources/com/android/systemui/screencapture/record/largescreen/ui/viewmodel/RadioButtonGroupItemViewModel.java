package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RadioButtonGroupItemViewModel {
    public final String contentDescription;
    public final boolean isSelected;
    public final String label;
    public final Function0 onClick;
    public final Icon selectedIcon;
    public final Icon unselectedIcon;

    public RadioButtonGroupItemViewModel(String str, Icon icon, Icon icon2, boolean z, Function0 function0, String str2) {
        this.label = str;
        this.selectedIcon = icon;
        this.unselectedIcon = icon2;
        this.isSelected = z;
        this.onClick = function0;
        this.contentDescription = str2;
        if ((icon != null) != (icon2 != null)) {
            throw new IllegalArgumentException("selectedIcon and unselectedIcon must both be provided or both be null.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadioButtonGroupItemViewModel)) {
            return false;
        }
        RadioButtonGroupItemViewModel radioButtonGroupItemViewModel = (RadioButtonGroupItemViewModel) obj;
        return Intrinsics.areEqual(this.label, radioButtonGroupItemViewModel.label) && Intrinsics.areEqual(this.selectedIcon, radioButtonGroupItemViewModel.selectedIcon) && Intrinsics.areEqual(this.unselectedIcon, radioButtonGroupItemViewModel.unselectedIcon) && this.isSelected == radioButtonGroupItemViewModel.isSelected && Intrinsics.areEqual(this.onClick, radioButtonGroupItemViewModel.onClick) && Intrinsics.areEqual(this.contentDescription, radioButtonGroupItemViewModel.contentDescription);
    }

    public final int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Icon icon = this.selectedIcon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.unselectedIcon;
        int iHashCode3 = (this.onClick.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iHashCode2 + (icon2 == null ? 0 : icon2.hashCode())) * 31, 31, this.isSelected)) * 31;
        String str2 = this.contentDescription;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "RadioButtonGroupItemViewModel(label=" + this.label + ", selectedIcon=" + this.selectedIcon + ", unselectedIcon=" + this.unselectedIcon + ", isSelected=" + this.isSelected + ", onClick=" + this.onClick + ", contentDescription=" + this.contentDescription + ")";
    }

    public RadioButtonGroupItemViewModel(String str, Icon icon, boolean z, Function0 function0, String str2, int i) {
        this((i & 1) != 0 ? null : str, icon, icon, z, function0, (i & 16) != 0 ? null : str2);
    }
}
