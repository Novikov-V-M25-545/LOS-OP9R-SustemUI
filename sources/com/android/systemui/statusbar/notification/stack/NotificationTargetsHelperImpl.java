package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationTargetsHelperImpl {
    public static MagneticRoundableTarget toMagneticRoundableTarget(ExpandableView expandableView, boolean z) {
        return new MagneticRoundableTarget(expandableView, z ? expandableView.mMagneticRowListener : null);
    }
}
