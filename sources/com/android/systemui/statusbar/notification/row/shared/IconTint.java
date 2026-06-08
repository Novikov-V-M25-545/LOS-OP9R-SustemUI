package com.android.systemui.statusbar.notification.row.shared;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconTint {
    public BlendMode blendMode;
    public ColorStateList tintList;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconTint)) {
            return false;
        }
        IconTint iconTint = (IconTint) obj;
        return Intrinsics.areEqual(this.tintList, iconTint.tintList) && this.blendMode == iconTint.blendMode;
    }

    public final int hashCode() {
        return this.blendMode.hashCode() + (this.tintList.hashCode() * 31);
    }

    public final String toString() {
        return "IconTint(tintList=" + this.tintList + ", blendMode=" + this.blendMode + ")";
    }
}
