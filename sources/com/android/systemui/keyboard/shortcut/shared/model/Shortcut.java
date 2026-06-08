package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Shortcut {
    public final String className;
    public final List commands;
    public final boolean containsCustomShortcutCommands;
    public final boolean containsDefaultShortcutCommands;
    public final String contentDescription;
    public final ShortcutIcon icon;
    public final boolean isCustomizable;
    public final String label;
    public final String pkgName;

    public Shortcut(String str, List list, ShortcutIcon shortcutIcon, String str2, boolean z, String str3, String str4) {
        boolean z2;
        this.label = str;
        this.commands = list;
        this.icon = shortcutIcon;
        this.contentDescription = str2;
        this.isCustomizable = z;
        this.pkgName = str3;
        this.className = str4;
        boolean z3 = true;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ShortcutCommand) it.next()).isCustom) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        this.containsCustomShortcutCommands = z2;
        List list2 = this.commands;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((ShortcutCommand) it2.next()).isCustom) {
                    break;
                }
            }
            z3 = false;
        } else {
            z3 = false;
        }
        this.containsDefaultShortcutCommands = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shortcut)) {
            return false;
        }
        Shortcut shortcut = (Shortcut) obj;
        return Intrinsics.areEqual(this.label, shortcut.label) && Intrinsics.areEqual(this.commands, shortcut.commands) && Intrinsics.areEqual(this.icon, shortcut.icon) && Intrinsics.areEqual(this.contentDescription, shortcut.contentDescription) && this.isCustomizable == shortcut.isCustomizable && Intrinsics.areEqual(this.pkgName, shortcut.pkgName) && Intrinsics.areEqual(this.className, shortcut.className);
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.commands, this.label.hashCode() * 31, 31);
        ShortcutIcon shortcutIcon = this.icon;
        return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (shortcutIcon == null ? 0 : shortcutIcon.hashCode())) * 31, this.contentDescription, 31), 31, this.isCustomizable), this.pkgName, 31);
    }

    public final String toString() {
        List list = this.commands;
        StringBuilder sb = new StringBuilder("Shortcut(label=");
        sb.append(this.label);
        sb.append(", commands=");
        sb.append(list);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", contentDescription=");
        sb.append(this.contentDescription);
        sb.append(", isCustomizable=");
        sb.append(this.isCustomizable);
        sb.append(", pkgName=");
        sb.append(this.pkgName);
        sb.append(", className=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, this.className, ")");
    }

    public /* synthetic */ Shortcut(String str, List list, ShortcutIcon shortcutIcon, boolean z, String str2, String str3, int i) {
        this(str, list, shortcutIcon, "", (i & 16) != 0 ? true : z, (i & 32) != 0 ? "" : str2, (i & 64) != 0 ? "" : str3);
    }
}
