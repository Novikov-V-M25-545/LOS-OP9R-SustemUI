package com.android.systemui.volume.dialog.sliders.domain.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSlidersModel {
    public List floatingSliders;
    public VolumeDialogSliderType slider;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogSlidersModel)) {
            return false;
        }
        VolumeDialogSlidersModel volumeDialogSlidersModel = (VolumeDialogSlidersModel) obj;
        return Intrinsics.areEqual(this.slider, volumeDialogSlidersModel.slider) && Intrinsics.areEqual(this.floatingSliders, volumeDialogSlidersModel.floatingSliders);
    }

    public final int hashCode() {
        return this.floatingSliders.hashCode() + (this.slider.hashCode() * 31);
    }

    public final String toString() {
        return "VolumeDialogSlidersModel(slider=" + this.slider + ", floatingSliders=" + this.floatingSliders + ")";
    }
}
