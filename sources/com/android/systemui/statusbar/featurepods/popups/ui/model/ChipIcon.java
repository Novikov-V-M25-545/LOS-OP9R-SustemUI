package com.android.systemui.statusbar.featurepods.popups.ui.model;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.featurepods.media.ui.viewmodel.MediaControlChipViewModel$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChipIcon {
    public final Icon icon;
    public final Function0 onClick;

    public ChipIcon(Icon icon, MediaControlChipViewModel$$ExternalSyntheticLambda0 mediaControlChipViewModel$$ExternalSyntheticLambda0) {
        this.icon = icon;
        this.onClick = mediaControlChipViewModel$$ExternalSyntheticLambda0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChipIcon)) {
            return false;
        }
        ChipIcon chipIcon = (ChipIcon) obj;
        return Intrinsics.areEqual(this.icon, chipIcon.icon) && Intrinsics.areEqual(this.onClick, chipIcon.onClick);
    }

    public final int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        Function0 function0 = this.onClick;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        return "ChipIcon(icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }
}
