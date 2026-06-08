package com.android.systemui.statusbar.chips.ui.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultipleOngoingActivityChipsModel {
    public final List active;
    public final List inactive;
    public final List overflow;

    public MultipleOngoingActivityChipsModel(List list, List list2, List list3) {
        this.active = list;
        this.overflow = list2;
        this.inactive = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultipleOngoingActivityChipsModel)) {
            return false;
        }
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = (MultipleOngoingActivityChipsModel) obj;
        return Intrinsics.areEqual(this.active, multipleOngoingActivityChipsModel.active) && Intrinsics.areEqual(this.overflow, multipleOngoingActivityChipsModel.overflow) && Intrinsics.areEqual(this.inactive, multipleOngoingActivityChipsModel.inactive);
    }

    public final int hashCode() {
        return this.inactive.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.overflow, this.active.hashCode() * 31, 31);
    }

    public final String toString() {
        return "MultipleOngoingActivityChipsModel(active=" + this.active + ", overflow=" + this.overflow + ", inactive=" + this.inactive + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultipleOngoingActivityChipsModel() {
        EmptyList emptyList = EmptyList.INSTANCE;
        this(emptyList, emptyList, emptyList);
    }
}
