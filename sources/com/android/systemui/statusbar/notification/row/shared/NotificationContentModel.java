package com.android.systemui.statusbar.notification.row.shared;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationContentModel {
    public HeadsUpStatusBarModel headsUpStatusBarModel;
    public SingleLineViewModel publicSingleLineViewModel;
    public SingleLineViewModel singleLineViewModel;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationContentModel)) {
            return false;
        }
        NotificationContentModel notificationContentModel = (NotificationContentModel) obj;
        return Intrinsics.areEqual(this.headsUpStatusBarModel, notificationContentModel.headsUpStatusBarModel) && Intrinsics.areEqual(this.singleLineViewModel, notificationContentModel.singleLineViewModel) && Intrinsics.areEqual(this.publicSingleLineViewModel, notificationContentModel.publicSingleLineViewModel);
    }

    public final int hashCode() {
        int iHashCode = this.headsUpStatusBarModel.hashCode() * 31;
        SingleLineViewModel singleLineViewModel = this.singleLineViewModel;
        int iHashCode2 = (iHashCode + (singleLineViewModel == null ? 0 : singleLineViewModel.hashCode())) * 31;
        SingleLineViewModel singleLineViewModel2 = this.publicSingleLineViewModel;
        return iHashCode2 + (singleLineViewModel2 != null ? singleLineViewModel2.hashCode() : 0);
    }

    public final String toString() {
        return "NotificationContentModel(headsUpStatusBarModel=" + this.headsUpStatusBarModel + ", singleLineViewModel=" + this.singleLineViewModel + ", publicSingleLineViewModel=" + this.publicSingleLineViewModel + ")";
    }
}
