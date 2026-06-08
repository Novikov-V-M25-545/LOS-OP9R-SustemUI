package com.android.systemui.keyboard.shortcut.data.model;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InternalGroupsSource {
    public List groups;
    public ShortcutCategoryType type;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalGroupsSource)) {
            return false;
        }
        InternalGroupsSource internalGroupsSource = (InternalGroupsSource) obj;
        return Intrinsics.areEqual(this.groups, internalGroupsSource.groups) && Intrinsics.areEqual(this.type, internalGroupsSource.type);
    }

    public final int hashCode() {
        return this.type.hashCode() + (this.groups.hashCode() * 31);
    }

    public final String toString() {
        return "InternalGroupsSource(groups=" + this.groups + ", type=" + this.type + ")";
    }
}
