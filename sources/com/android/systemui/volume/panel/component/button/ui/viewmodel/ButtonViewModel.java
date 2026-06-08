package com.android.systemui.volume.panel.component.button.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ButtonViewModel {
    public final Icon icon;
    public final boolean isActive;
    public final String label;
    public final String stateDescription;

    public ButtonViewModel(Icon icon, String str, boolean z, String str2) {
        this.icon = icon;
        this.label = str;
        this.isActive = z;
        this.stateDescription = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonViewModel)) {
            return false;
        }
        ButtonViewModel buttonViewModel = (ButtonViewModel) obj;
        return Intrinsics.areEqual(this.icon, buttonViewModel.icon) && Intrinsics.areEqual(this.label, buttonViewModel.label) && this.isActive == buttonViewModel.isActive && Intrinsics.areEqual(this.stateDescription, buttonViewModel.stateDescription);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icon.hashCode() * 31, this.label, 31), 31, this.isActive);
        String str = this.stateDescription;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ButtonViewModel(icon=" + this.icon + ", label=" + this.label + ", isActive=" + this.isActive + ", stateDescription=" + this.stateDescription + ")";
    }
}
