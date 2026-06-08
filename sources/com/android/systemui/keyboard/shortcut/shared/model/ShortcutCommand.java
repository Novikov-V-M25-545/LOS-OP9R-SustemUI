package com.android.systemui.keyboard.shortcut.shared.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCommand {
    public boolean isCustom;
    public List keys;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutCommand)) {
            return false;
        }
        ShortcutCommand shortcutCommand = (ShortcutCommand) obj;
        return Intrinsics.areEqual(this.keys, shortcutCommand.keys) && this.isCustom == shortcutCommand.isCustom;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isCustom) + (this.keys.hashCode() * 31);
    }

    public final String toString() {
        return "ShortcutCommand(keys=" + this.keys + ", isCustom=" + this.isCustom + ")";
    }
}
