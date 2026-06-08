package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleHeaderGutsViewModel {
    public int bundleIcon;
    public BundleHeaderGutsContent$$ExternalSyntheticLambda1 closeGuts;
    public BundleHeaderGutsContent$$ExternalSyntheticLambda0 disableBundle;
    public NotificationMenuRow$$ExternalSyntheticLambda1 onDismissClicked;
    public NotificationMenuRow$$ExternalSyntheticLambda0 onSettingsClicked;
    public int summaryText;
    public ParcelableSnapshotMutableState switchState$delegate;
    public int titleText;

    public final boolean getSwitchState() {
        return ((Boolean) this.switchState$delegate.getValue()).booleanValue();
    }
}
