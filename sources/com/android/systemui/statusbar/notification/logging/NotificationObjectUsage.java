package com.android.systemui.statusbar.notification.logging;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationObjectUsage {
    public int bigPicture;
    public int extender;
    public int extras;
    public boolean hasCustomView;
    public int largeIcon;
    public int smallIcon;
    public int style;
    public int styleIcon;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationObjectUsage)) {
            return false;
        }
        NotificationObjectUsage notificationObjectUsage = (NotificationObjectUsage) obj;
        return this.smallIcon == notificationObjectUsage.smallIcon && this.largeIcon == notificationObjectUsage.largeIcon && this.extras == notificationObjectUsage.extras && this.style == notificationObjectUsage.style && this.styleIcon == notificationObjectUsage.styleIcon && this.bigPicture == notificationObjectUsage.bigPicture && this.extender == notificationObjectUsage.extender && this.hasCustomView == notificationObjectUsage.hasCustomView;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasCustomView) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.extender, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bigPicture, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.styleIcon, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.style, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.extras, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.largeIcon, Integer.hashCode(this.smallIcon) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        int i = this.smallIcon;
        int i2 = this.largeIcon;
        int i3 = this.extras;
        int i4 = this.style;
        int i5 = this.styleIcon;
        int i6 = this.bigPicture;
        int i7 = this.extender;
        boolean z = this.hasCustomView;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "NotificationObjectUsage(smallIcon=", ", largeIcon=", ", extras=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, i3, ", style=", i4, ", styleIcon=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, i5, ", bigPicture=", i6, ", extender=");
        sbM.append(i7);
        sbM.append(", hasCustomView=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
