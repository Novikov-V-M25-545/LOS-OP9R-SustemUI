package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderStateModel {
    public Icon.Loaded icon;
    public boolean isDisabled;
    public String label;
    public float value;
    public ClosedFloatRange valueRange;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogSliderStateModel)) {
            return false;
        }
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = (VolumeDialogSliderStateModel) obj;
        return Float.compare(this.value, volumeDialogSliderStateModel.value) == 0 && this.isDisabled == volumeDialogSliderStateModel.isDisabled && this.valueRange.equals(volumeDialogSliderStateModel.valueRange) && Intrinsics.areEqual(this.icon, volumeDialogSliderStateModel.icon) && Intrinsics.areEqual(this.label, volumeDialogSliderStateModel.label);
    }

    public final int hashCode() {
        return this.label.hashCode() + ((this.icon.hashCode() + ((this.valueRange.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Float.hashCode(this.value) * 31, 31, this.isDisabled)) * 31)) * 31);
    }

    public final String toString() {
        float f = this.value;
        boolean z = this.isDisabled;
        ClosedFloatRange closedFloatRange = this.valueRange;
        Icon.Loaded loaded = this.icon;
        String str = this.label;
        StringBuilder sb = new StringBuilder("VolumeDialogSliderStateModel(value=");
        sb.append(f);
        sb.append(", isDisabled=");
        sb.append(z);
        sb.append(", valueRange=");
        sb.append(closedFloatRange);
        sb.append(", icon=");
        sb.append(loaded);
        sb.append(", label=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}
