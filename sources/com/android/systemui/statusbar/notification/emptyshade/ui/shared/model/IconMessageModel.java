package com.android.systemui.statusbar.notification.emptyshade.ui.shared.model;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconMessageModel {
    public final Icon icon;
    public final String message;

    public IconMessageModel(Icon icon, String str) {
        this.icon = icon;
        this.message = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconMessageModel)) {
            return false;
        }
        IconMessageModel iconMessageModel = (IconMessageModel) obj;
        return Intrinsics.areEqual(this.icon, iconMessageModel.icon) && Intrinsics.areEqual(this.message, iconMessageModel.message);
    }

    public final int hashCode() {
        return this.message.hashCode() + (this.icon.hashCode() * 31);
    }

    public final String toString() {
        return "IconMessageModel(icon=" + this.icon + ", message=" + this.message + ")";
    }
}
