package com.android.systemui.qs.composefragment.ui;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationScrimClipParams implements Diffable {
    public final int bottom;
    public final int leftInset;
    public final int radius;
    public final int rightInset;
    public final int top;

    public /* synthetic */ NotificationScrimClipParams() {
        this(0, 0, 0, 0, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationScrimClipParams)) {
            return false;
        }
        NotificationScrimClipParams notificationScrimClipParams = (NotificationScrimClipParams) obj;
        return this.top == notificationScrimClipParams.top && this.bottom == notificationScrimClipParams.bottom && this.leftInset == notificationScrimClipParams.leftInset && this.rightInset == notificationScrimClipParams.rightInset && this.radius == notificationScrimClipParams.radius;
    }

    public final int hashCode() {
        return Integer.hashCode(this.radius) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.rightInset, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.leftInset, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bottom, Integer.hashCode(this.top) * 31, 31), 31), 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        NotificationScrimClipParams notificationScrimClipParams = (NotificationScrimClipParams) diffable;
        int i = notificationScrimClipParams.top;
        int i2 = this.top;
        if (i2 != i) {
            tableRowLogger.logChange(i2, "top");
        }
        int i3 = notificationScrimClipParams.bottom;
        int i4 = this.bottom;
        if (i4 != i3) {
            tableRowLogger.logChange(i4, "bottom");
        }
        int i5 = notificationScrimClipParams.leftInset;
        int i6 = this.leftInset;
        if (i6 != i5) {
            tableRowLogger.logChange(i6, "left_inset");
        }
        int i7 = notificationScrimClipParams.rightInset;
        int i8 = this.rightInset;
        if (i8 != i7) {
            tableRowLogger.logChange(i8, "right_inset");
        }
        int i9 = notificationScrimClipParams.radius;
        int i10 = this.radius;
        if (i10 != i9) {
            tableRowLogger.logChange(i10, "radius");
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange(this.top, "top");
        tableRowLogger.logChange(this.bottom, "bottom");
        tableRowLogger.logChange(this.leftInset, "left_inset");
        tableRowLogger.logChange(this.rightInset, "right_inset");
        tableRowLogger.logChange(this.radius, "radius");
    }

    public final String toString() {
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.top, this.bottom, "NotificationScrimClipParams(top=", ", bottom=", ", leftInset=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, this.leftInset, ", rightInset=", this.rightInset, ", radius=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, this.radius, ")");
    }

    public NotificationScrimClipParams(int i, int i2, int i3, int i4, int i5) {
        this.top = i;
        this.bottom = i2;
        this.leftInset = i3;
        this.rightInset = i4;
        this.radius = i5;
    }
}
