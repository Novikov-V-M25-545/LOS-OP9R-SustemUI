package com.android.systemui.statusbar.notification.shelf;

import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShelfBackgroundView extends NotificationBackgroundView {
    public boolean alignToEnd;

    public NotificationShelfBackgroundView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundView
    public boolean isAlignedToRight() {
        return isLayoutRtl() ^ this.alignToEnd;
    }

    public /* synthetic */ NotificationShelfBackgroundView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public NotificationShelfBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
