package com.android.systemui.volume.panel.component.spatial.ui.viewmodel;

import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SpatialAudioButtonViewModel {
    public ButtonViewModel button;
    public SpatialAudioEnabledModel model;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpatialAudioButtonViewModel)) {
            return false;
        }
        SpatialAudioButtonViewModel spatialAudioButtonViewModel = (SpatialAudioButtonViewModel) obj;
        return Intrinsics.areEqual(this.model, spatialAudioButtonViewModel.model) && Intrinsics.areEqual(this.button, spatialAudioButtonViewModel.button);
    }

    public final int hashCode() {
        return this.button.hashCode() + (this.model.hashCode() * 31);
    }

    public final String toString() {
        return "SpatialAudioButtonViewModel(model=" + this.model + ", button=" + this.button + ")";
    }
}
