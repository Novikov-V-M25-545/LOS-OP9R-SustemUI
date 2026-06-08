package com.android.systemui.statusbar.notification.shared;

import android.graphics.drawable.Icon;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveBundleModel extends ActivePipelineEntryModel {
    public List children;
    public Icon icon;
    public String key;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveBundleModel)) {
            return false;
        }
        ActiveBundleModel activeBundleModel = (ActiveBundleModel) obj;
        return Intrinsics.areEqual(this.key, activeBundleModel.key) && Intrinsics.areEqual(this.icon, activeBundleModel.icon) && Intrinsics.areEqual(this.children, activeBundleModel.children);
    }

    public final int hashCode() {
        return this.children.hashCode() + ((this.icon.hashCode() + (this.key.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ActiveBundleModel(key=" + this.key + ", icon=" + this.icon + ", children=" + this.children + ")";
    }
}
