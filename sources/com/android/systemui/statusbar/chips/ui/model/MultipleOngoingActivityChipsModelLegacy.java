package com.android.systemui.statusbar.chips.ui.model;

import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultipleOngoingActivityChipsModelLegacy {
    public final OngoingActivityChipModel primary;
    public final OngoingActivityChipModel secondary;

    public MultipleOngoingActivityChipsModelLegacy(OngoingActivityChipModel ongoingActivityChipModel, OngoingActivityChipModel ongoingActivityChipModel2) {
        this.primary = ongoingActivityChipModel;
        this.secondary = ongoingActivityChipModel2;
        if ((ongoingActivityChipModel instanceof OngoingActivityChipModel.Inactive) && (ongoingActivityChipModel2 instanceof OngoingActivityChipModel.Active)) {
            throw new IllegalArgumentException("`secondary` cannot be Active if `primary` is Inactive");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultipleOngoingActivityChipsModelLegacy)) {
            return false;
        }
        MultipleOngoingActivityChipsModelLegacy multipleOngoingActivityChipsModelLegacy = (MultipleOngoingActivityChipsModelLegacy) obj;
        return Intrinsics.areEqual(this.primary, multipleOngoingActivityChipsModelLegacy.primary) && Intrinsics.areEqual(this.secondary, multipleOngoingActivityChipsModelLegacy.secondary);
    }

    public final int hashCode() {
        return this.secondary.hashCode() + (this.primary.hashCode() * 31);
    }

    public final String toString() {
        return "MultipleOngoingActivityChipsModelLegacy(primary=" + this.primary + ", secondary=" + this.secondary + ")";
    }
}
