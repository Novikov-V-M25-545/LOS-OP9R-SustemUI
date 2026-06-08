package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutIcon {
    public final String packageName;
    public final int resourceId;

    public ShortcutIcon(String str, int i) {
        this.packageName = str;
        this.resourceId = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutIcon)) {
            return false;
        }
        ShortcutIcon shortcutIcon = (ShortcutIcon) obj;
        return Intrinsics.areEqual(this.packageName, shortcutIcon.packageName) && this.resourceId == shortcutIcon.resourceId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.resourceId) + (this.packageName.hashCode() * 31);
    }

    public final String toString() {
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(this.resourceId, "ShortcutIcon(packageName=", this.packageName, ", resourceId=", ")");
    }
}
