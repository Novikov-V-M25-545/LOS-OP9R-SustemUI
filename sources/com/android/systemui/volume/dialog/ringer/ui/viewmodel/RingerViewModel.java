package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RingerViewModel {
    public List availableButtons;
    public int currentButtonIndex;
    public RingerDrawerState drawerState;
    public RingerButtonViewModel selectedButton;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RingerViewModel)) {
            return false;
        }
        RingerViewModel ringerViewModel = (RingerViewModel) obj;
        return Intrinsics.areEqual(this.availableButtons, ringerViewModel.availableButtons) && this.currentButtonIndex == ringerViewModel.currentButtonIndex && Intrinsics.areEqual(this.selectedButton, ringerViewModel.selectedButton) && Intrinsics.areEqual(this.drawerState, ringerViewModel.drawerState);
    }

    public final int hashCode() {
        return this.drawerState.hashCode() + ((this.selectedButton.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.currentButtonIndex, this.availableButtons.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "RingerViewModel(availableButtons=" + this.availableButtons + ", currentButtonIndex=" + this.currentButtonIndex + ", selectedButton=" + this.selectedButton + ", drawerState=" + this.drawerState + ")";
    }
}
