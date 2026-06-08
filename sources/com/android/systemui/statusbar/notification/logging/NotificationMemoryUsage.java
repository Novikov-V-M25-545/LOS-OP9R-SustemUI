package com.android.systemui.statusbar.notification.logging;

import android.app.Notification;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationMemoryUsage {
    public Notification notification;
    public String notificationKey;
    public NotificationObjectUsage objectUsage;
    public String packageName;
    public int uid;
    public List viewUsage;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationMemoryUsage)) {
            return false;
        }
        NotificationMemoryUsage notificationMemoryUsage = (NotificationMemoryUsage) obj;
        return Intrinsics.areEqual(this.packageName, notificationMemoryUsage.packageName) && this.uid == notificationMemoryUsage.uid && Intrinsics.areEqual(this.notificationKey, notificationMemoryUsage.notificationKey) && Intrinsics.areEqual(this.notification, notificationMemoryUsage.notification) && Intrinsics.areEqual(this.objectUsage, notificationMemoryUsage.objectUsage) && Intrinsics.areEqual(this.viewUsage, notificationMemoryUsage.viewUsage);
    }

    public final int hashCode() {
        return this.viewUsage.hashCode() + ((this.objectUsage.hashCode() + ((this.notification.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.uid, this.packageName.hashCode() * 31, 31), this.notificationKey, 31)) * 31)) * 31);
    }

    public final String toString() {
        String str = this.packageName;
        int i = this.uid;
        String str2 = this.notificationKey;
        Notification notification = this.notification;
        NotificationObjectUsage notificationObjectUsage = this.objectUsage;
        List list = this.viewUsage;
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "NotificationMemoryUsage(packageName=", str, ", uid=", ", notificationKey=");
        sbM791m.append(str2);
        sbM791m.append(", notification=");
        sbM791m.append(notification);
        sbM791m.append(", objectUsage=");
        sbM791m.append(notificationObjectUsage);
        sbM791m.append(", viewUsage=");
        sbM791m.append(list);
        sbM791m.append(")");
        return sbM791m.toString();
    }
}
