package com.android.systemui.statusbar.notification.row;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRowController$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ ExpandableNotificationRow f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zUsesTransparentBackground = expandableNotificationRow.usesTransparentBackground();
        expandableNotificationRow.mIsBlurSupported = zBooleanValue;
        if (zUsesTransparentBackground != expandableNotificationRow.usesTransparentBackground()) {
            expandableNotificationRow.updateBackgroundTint();
        }
    }
}
