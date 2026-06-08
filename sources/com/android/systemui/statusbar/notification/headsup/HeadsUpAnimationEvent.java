package com.android.systemui.statusbar.notification.headsup;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpAnimationEvent {
    public boolean hasStatusBarChip;
    public boolean isHeadsUpAppearance;
    public ExpandableNotificationRow row;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeadsUpAnimationEvent)) {
            return false;
        }
        HeadsUpAnimationEvent headsUpAnimationEvent = (HeadsUpAnimationEvent) obj;
        return Intrinsics.areEqual(this.row, headsUpAnimationEvent.row) && this.isHeadsUpAppearance == headsUpAnimationEvent.isHeadsUpAppearance && this.hasStatusBarChip == headsUpAnimationEvent.hasStatusBarChip;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasStatusBarChip) + TransitionData$$ExternalSyntheticOutline0.m(this.row.hashCode() * 31, 31, this.isHeadsUpAppearance);
    }

    public final String toString() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        boolean z = this.isHeadsUpAppearance;
        boolean z2 = this.hasStatusBarChip;
        StringBuilder sb = new StringBuilder("HeadsUpAnimationEvent(row=");
        sb.append(expandableNotificationRow);
        sb.append(", isHeadsUpAppearance=");
        sb.append(z);
        sb.append(", hasStatusBarChip=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, ")");
    }
}
