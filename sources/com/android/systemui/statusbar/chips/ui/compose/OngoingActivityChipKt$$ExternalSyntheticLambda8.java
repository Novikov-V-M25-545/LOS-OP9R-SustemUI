package com.android.systemui.statusbar.chips.ui.compose;

import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore f$0;
    public /* synthetic */ OngoingActivityChipModel.ChipIcon f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.iconView(((OngoingActivityChipModel.ChipIcon.StatusBarNotificationIcon) this.f$1).notificationKey);
    }
}
