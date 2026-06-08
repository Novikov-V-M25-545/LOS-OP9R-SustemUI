package com.android.systemui.keyboard.shortcut.data.model;

import android.graphics.drawable.Icon;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InternalKeyboardShortcutInfo {
    public final char baseCharacter;
    public final Icon icon;
    public final boolean isCustomShortcut;
    public final int keycode;
    public final String label;
    public final int modifiers;

    public InternalKeyboardShortcutInfo(String str, int i, int i2, char c, Icon icon, int i3) {
        str = (i3 & 1) != 0 ? "" : str;
        c = (i3 & 8) != 0 ? (char) 0 : c;
        icon = (i3 & 16) != 0 ? null : icon;
        boolean z = (i3 & 32) == 0;
        this.label = str;
        this.keycode = i;
        this.modifiers = i2;
        this.baseCharacter = c;
        this.icon = icon;
        this.isCustomShortcut = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalKeyboardShortcutInfo)) {
            return false;
        }
        InternalKeyboardShortcutInfo internalKeyboardShortcutInfo = (InternalKeyboardShortcutInfo) obj;
        return Intrinsics.areEqual(this.label, internalKeyboardShortcutInfo.label) && this.keycode == internalKeyboardShortcutInfo.keycode && this.modifiers == internalKeyboardShortcutInfo.modifiers && this.baseCharacter == internalKeyboardShortcutInfo.baseCharacter && Intrinsics.areEqual(this.icon, internalKeyboardShortcutInfo.icon) && this.isCustomShortcut == internalKeyboardShortcutInfo.isCustomShortcut;
    }

    public final int hashCode() {
        int iHashCode = (Character.hashCode(this.baseCharacter) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.modifiers, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.keycode, this.label.hashCode() * 31, 31), 31)) * 31;
        Icon icon = this.icon;
        return Boolean.hashCode(this.isCustomShortcut) + ((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31);
    }

    public final String toString() {
        Icon icon = this.icon;
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.keycode, "InternalKeyboardShortcutInfo(label=", this.label, ", keycode=", ", modifiers=");
        sbM791m.append(this.modifiers);
        sbM791m.append(", baseCharacter=");
        sbM791m.append(this.baseCharacter);
        sbM791m.append(", icon=");
        sbM791m.append(icon);
        sbM791m.append(", isCustomShortcut=");
        sbM791m.append(this.isCustomShortcut);
        sbM791m.append(")");
        return sbM791m.toString();
    }
}
