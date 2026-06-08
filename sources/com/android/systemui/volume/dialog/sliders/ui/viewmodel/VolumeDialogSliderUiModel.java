package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderUiModel {
    public List floatingSliderComponent;
    public VolumeDialogSliderComponent sliderComponent;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogSliderUiModel)) {
            return false;
        }
        VolumeDialogSliderUiModel volumeDialogSliderUiModel = (VolumeDialogSliderUiModel) obj;
        return Intrinsics.areEqual(this.sliderComponent, volumeDialogSliderUiModel.sliderComponent) && Intrinsics.areEqual(this.floatingSliderComponent, volumeDialogSliderUiModel.floatingSliderComponent);
    }

    public final int hashCode() {
        return this.floatingSliderComponent.hashCode() + (this.sliderComponent.hashCode() * 31);
    }

    public final String toString() {
        return "VolumeDialogSliderUiModel(sliderComponent=" + this.sliderComponent + ", floatingSliderComponent=" + this.floatingSliderComponent + ")";
    }
}
