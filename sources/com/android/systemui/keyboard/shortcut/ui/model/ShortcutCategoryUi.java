package com.android.systemui.keyboard.shortcut.ui.model;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCategoryUi {
    public boolean containsCustomShortcuts;
    public IconSource iconSource;
    public String label;
    public List subCategories;
    public ShortcutCategoryType type;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutCategoryUi)) {
            return false;
        }
        ShortcutCategoryUi shortcutCategoryUi = (ShortcutCategoryUi) obj;
        return Intrinsics.areEqual(this.label, shortcutCategoryUi.label) && Intrinsics.areEqual(this.iconSource, shortcutCategoryUi.iconSource) && Intrinsics.areEqual(this.type, shortcutCategoryUi.type) && Intrinsics.areEqual(this.subCategories, shortcutCategoryUi.subCategories);
    }

    public final int hashCode() {
        return this.subCategories.hashCode() + ((this.type.hashCode() + ((this.iconSource.hashCode() + (this.label.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ShortcutCategoryUi(label=" + this.label + ", iconSource=" + this.iconSource + ", type=" + this.type + ", subCategories=" + this.subCategories + ")";
    }
}
