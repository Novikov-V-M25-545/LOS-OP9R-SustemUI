package com.android.systemui.statusbar.notification.promoted.shared.model;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PromotedNotificationContentModel$NotifIcon$AppIcon extends PromotedNotificationContentModel.When {
    public Drawable drawable;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PromotedNotificationContentModel$NotifIcon$AppIcon) && Intrinsics.areEqual(this.drawable, ((PromotedNotificationContentModel$NotifIcon$AppIcon) obj).drawable);
    }

    public final int hashCode() {
        return this.drawable.hashCode();
    }

    public final String toString() {
        return "AppIcon(drawable=" + this.drawable + ")";
    }
}
