package com.android.systemui.keyboard.shortcut.shared.model;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutSubCategory {
    public final boolean containsCustomShortcuts;
    public final String label;
    public final List shortcuts;

    public ShortcutSubCategory(String str, List list) {
        this.label = str;
        this.shortcuts = list;
        boolean z = false;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Shortcut) it.next()).containsCustomShortcutCommands) {
                    z = true;
                    break;
                }
            }
        }
        this.containsCustomShortcuts = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutSubCategory)) {
            return false;
        }
        ShortcutSubCategory shortcutSubCategory = (ShortcutSubCategory) obj;
        return Intrinsics.areEqual(this.label, shortcutSubCategory.label) && Intrinsics.areEqual(this.shortcuts, shortcutSubCategory.shortcuts);
    }

    public final int hashCode() {
        return this.shortcuts.hashCode() + (this.label.hashCode() * 31);
    }

    public final String toString() {
        return "ShortcutSubCategory(label=" + this.label + ", shortcuts=" + this.shortcuts + ")";
    }
}
