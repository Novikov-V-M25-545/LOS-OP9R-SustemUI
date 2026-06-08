package com.android.systemui.statusbar.notification.logging;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationViewUsage {
    public int customViews;
    public int largeIcon;
    public int smallIcon;
    public int softwareBitmapsPenalty;
    public int style;
    public int systemIcons;
    public ViewType viewType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationViewUsage)) {
            return false;
        }
        NotificationViewUsage notificationViewUsage = (NotificationViewUsage) obj;
        return this.viewType == notificationViewUsage.viewType && this.smallIcon == notificationViewUsage.smallIcon && this.largeIcon == notificationViewUsage.largeIcon && this.systemIcons == notificationViewUsage.systemIcons && this.style == notificationViewUsage.style && this.customViews == notificationViewUsage.customViews && this.softwareBitmapsPenalty == notificationViewUsage.softwareBitmapsPenalty;
    }

    public final int hashCode() {
        return Integer.hashCode(this.softwareBitmapsPenalty) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.customViews, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.style, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.systemIcons, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.largeIcon, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.smallIcon, this.viewType.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        ViewType viewType = this.viewType;
        int i = this.smallIcon;
        int i2 = this.largeIcon;
        int i3 = this.systemIcons;
        int i4 = this.style;
        int i5 = this.customViews;
        int i6 = this.softwareBitmapsPenalty;
        StringBuilder sb = new StringBuilder("NotificationViewUsage(viewType=");
        sb.append(viewType);
        sb.append(", smallIcon=");
        sb.append(i);
        sb.append(", largeIcon=");
        ViewPager$$ExternalSyntheticOutline0.m(sb, i2, ", systemIcons=", i3, ", style=");
        ViewPager$$ExternalSyntheticOutline0.m(sb, i4, ", customViews=", i5, ", softwareBitmapsPenalty=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i6, ")");
    }
}
