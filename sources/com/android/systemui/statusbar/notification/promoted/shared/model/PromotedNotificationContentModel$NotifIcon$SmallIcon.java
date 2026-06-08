package com.android.systemui.statusbar.notification.promoted.shared.model;

import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.statusbar.notification.row.LazyImage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PromotedNotificationContentModel$NotifIcon$SmallIcon extends PromotedNotificationContentModel.When {
    public LazyImage imageModel;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PromotedNotificationContentModel$NotifIcon$SmallIcon) && Intrinsics.areEqual(this.imageModel, ((PromotedNotificationContentModel$NotifIcon$SmallIcon) obj).imageModel);
    }

    public final int hashCode() {
        return this.imageModel.hashCode();
    }

    public final String toString() {
        return "SmallIcon(imageModel=" + this.imageModel + ")";
    }
}
