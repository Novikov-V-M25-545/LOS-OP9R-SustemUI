package com.android.systemui.statusbar.featurepods.av.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AvControlsChipModel {
    public final SensorActivityModel sensorActivityModel;

    public AvControlsChipModel(SensorActivityModel sensorActivityModel) {
        this.sensorActivityModel = sensorActivityModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AvControlsChipModel) && Intrinsics.areEqual(this.sensorActivityModel, ((AvControlsChipModel) obj).sensorActivityModel);
    }

    public final int hashCode() {
        return this.sensorActivityModel.hashCode();
    }

    public final String toString() {
        return "AvControlsChipModel(sensorActivityModel=" + this.sensorActivityModel + ")";
    }
}
